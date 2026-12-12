package analytics;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class EmployeeAnalytics {
    static List<Employee> loadEmployees(String fileName) throws IOException {
        try (Stream<String> lines = Files.lines(Path.of(fileName))) {
            return lines.skip(1)
                    .map(line -> line.split(","))
                    .map(p -> new Employee(
                            Integer.parseInt(p[0]),
                            p[1],
                            p[2],
                            Integer.parseInt(p[3]),
                            Integer.parseInt(p[4]),
                            p[5],
                            Integer.parseInt(p[6])
                    ))
                    .toList();
        }
    }
    public static void main(String[] args) throws IOException {
        List<Employee> employees = loadEmployees("employees.csv");
        System.out.println("Loaded: " +  employees.size() + " employees.");

        List<String> engineeringEmployees = employees.stream()
                .filter(e -> e.dept().equals("Engineering"))
                .map(Employee::name)
                .toList();

        System.out.println("List of all Employees in Engineering department" );
        System.out.println(engineeringEmployees);

        List<String> highSalary = employees.stream()
                .filter(e -> e.salary() > 80000)
                .map(Employee::name)
                .sorted()
                .toList();
        System.out.println("List of all Employees earning more than 80000" );
        System.out.println(highSalary);

        Map<String,Long> deptEmployeeCountMap = employees.stream()
                .collect(Collectors.groupingBy(Employee::dept, TreeMap::new, Collectors.counting()));
        System.out.println("Count of Employees based on Department");
        System.out.println(deptEmployeeCountMap);

        Map<String, Double> deptAvgSalary = employees.stream()
                .collect(Collectors.groupingBy(Employee::dept, Collectors.averagingInt(Employee::salary)));
        System.out.println("Average Salary per Department");
        System.out.println(deptAvgSalary);

        Optional<Employee> topEarner = employees.stream().max(Comparator.comparing(Employee::salary));
        Employee employee = topEarner.orElseThrow(() -> new IllegalStateException("No employees"));
        System.out.println("Highest Paid Employee: " + employee.name());

        List<String> topThreeEarner = employees.stream()
                .sorted(Comparator.comparing(Employee::salary).reversed())
                .limit(3)
                .map(Employee::name)
                .toList();
        System.out.println("List of Top 3 Earners");
        System.out.println(topThreeEarner);

        int totalSalaryBill = employees.stream().mapToInt(Employee::salary).sum();
        System.out.println("Total Salary bill: " + totalSalaryBill);

        boolean allOver21 = employees.stream()
                .allMatch(e -> e.age() > 21);
        System.out.println("All over 21? " + allOver21);

        boolean anyoneInPune = employees.stream()
                .anyMatch(e -> e.city().equals("Pune"));
        System.out.println("anyoneInPune? " + anyoneInPune);

        String allCities = employees.stream()
                .map(Employee::city)
                .distinct()
                .sorted()
                .collect(Collectors.joining(", "));
        System.out.println("All cities: " + allCities);

        Map<Boolean, List<Employee>> partitionedByYear = employees.stream()
                .collect(Collectors.partitioningBy(e -> e.joinYear() < 2020));

        List<Employee> employeeJoinedBefore2020 = partitionedByYear.get(true);
        List<Employee> employeeJoinedAfter2020orLater = partitionedByYear.get(false);

        System.out.println("Joined before 2020: ");
        System.out.println(employeeJoinedBefore2020);
        System.out.println("Joined after 2020 or Later: ");
        System.out.println(employeeJoinedAfter2020orLater);

        Map<String, Employee> highestPaidByDept = employees.stream()
                .collect(Collectors.groupingBy(
                        Employee::dept,
                        TreeMap::new,                                  // alphabetical by department
                        Collectors.collectingAndThen(
                                Collectors.maxBy(Comparator.comparingInt(Employee::salary)),
                                Optional::get)));                      // safe ONLY because groups are never empty

        highestPaidByDept.forEach((dept, emp) ->
                System.out.println(dept + " " + emp.name() + " (" +  emp.salary() + ")"));

        List<String> words = new ArrayList<>(List.of("the", "up", "down", "right", "left"));

        List<String> upper = words.stream()
                .map(String::toUpperCase)
                .collect(Collectors.toCollection(ArrayList::new));

        long count = employees.stream()
                .filter(e -> e.city().equals("Mumbai"))
                .count();

        List<Integer> nums = new ArrayList<>(List.of(1, 2, 3, 4, 5));
        List<Integer> evens = nums.stream()
                .filter(n -> n % 2 == 0)
                .collect(Collectors.toCollection(ArrayList::new));

        Optional<Employee> youngest = employees.stream().min(Comparator.comparingInt(Employee::age));
        Employee youngestEmployee = youngest.orElseThrow(() -> new IllegalStateException("No employees"));

        Map<String, List<String>> namesByCity = employees.stream()
                .collect(Collectors.groupingBy(Employee::city,Collectors.mapping(Employee::name,Collectors.toList())));


    }

}
