import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class genericsPlayground {
    public static <T extends Comparable<T>> T maxOf(List<T> list) {
        T max = list.get(0);
        for(T item : list){
            if(item.compareTo(max)>0){
                max = item;
            }
        }
        return max;
    }
    public static double sum(List<? extends Number> list){
        double sum = 0;
        for(Number item : list){
            sum += item.doubleValue();
        }
        return sum;
    }
    public static void main(String[] args) {
//        Pair<String, Integer> pair = new Pair<>("the", 3);
//        System.out.println(pair);

//        List<Integer> list = new ArrayList<>(List.of(3, 9, 4));
//        System.out.println(maxOf(list));
//
//        List<String> list1 = new ArrayList<>(List.of("pear", "apple", "zoo"));
//        System.out.println(maxOf(list1));

//        List<Integer> ints = new ArrayList<>(List.of(1, 2, 3));
//        List<Number> nums = ints;                         // (a) does this compile?
//        List<? extends Number> readOnly = ints;           // (b) does this compile?
//        readOnly.add(4);

//        List<Integer> list = new ArrayList<>(List.of(1, 2, 3, 4, 5));
//        System.out.println("Sum: " + sum(list));
//
//        List<Double> list1 = new ArrayList<>(List.of(1.3, 2.7, 3.4, 4.9, 5.4));
//        System.out.println("Sum: " + sum(list1));

        System.out.println(new ArrayList<String>().getClass() == new ArrayList<Integer>().getClass());
    }
}
