import java.util.*;

public class CollectionsPlayground {
    public static void main(String[] args) {
//        List<Integer> list = new ArrayList<>();
//        List<Integer> list2 = new LinkedList<>();
//
//        long start = System.currentTimeMillis();
//        System.out.println("Start time for ArrayList: " + start);
//        for (int i = 0; i < 100000; i++) {
//            list.add(0,i);
//        }
//        long end = System.currentTimeMillis();
//        System.out.println("End time for ArrayList: " + end);
//        System.out.println("Total time for ArrayList: " + (end - start));
//
//        long start2 = System.currentTimeMillis();
//        System.out.println("Start time2 for LinkedList: " + start2);
//        for(int i = 0; i < 100000; i++) {
//            list2.add(0,i);
//        }
//        long end2 = System.currentTimeMillis();
//        System.out.println("End time2 for LinkedList: " + end2);
//        System.out.println("Total time2 for LinkedList: " + (end2 - start2));
//
//
//        long start3 = System.currentTimeMillis();
//        System.out.println("Start time3 for using get() in ArrayList: " + start3);
//        for(int i = 0; i < 100000; i++) {
//            list.get(i);
//        }
//        long end3 = System.currentTimeMillis();
//        System.out.println("End time3 for using get() in ArrayList: " + end3);
//        System.out.println("Total time3 for using get() in ArrayList: " + (end3 - start3));
//
//        long start4 = System.currentTimeMillis();
//        System.out.println("Start time4 for using get() in LinkedList: " + start4);
//        for(int i = 0; i < 100000; i++) {
//            list2.get(i);
//        }
//        long end4 = System.currentTimeMillis();
//        System.out.println("End time4 for using get() in LinkedList: " + end4);
//        System.out.println("Total time4 for LinkedList: " + (end4 - start4));
//
//        Set<String> set = new HashSet<>();
//        set.add("banana");
//        set.add("apple");
//        set.add("cherry");
//        set.add("apple");
//        set.add("dates");
//        Set<String> set2 = new LinkedHashSet<>();
//        set2.add("banana");
//        set2.add("apple");
//        set2.add("cherry");
//        set2.add("apple");
//        set2.add("dates");
//        Set<String> set3 = new TreeSet<>();
//        set3.add("banana");
//        set3.add("apple");
//        set3.add("cherry");
//        set3.add("apple");
//        set3.add("dates");
//
//        System.out.println("Elements of First Set");
//        for(String s: set){
//            System.out.println(s);
//        }
//        System.out.println("Elements of Second Set");
//        for(String s: set2){
//            System.out.println(s);
//        }
//        System.out.println("Elements of Third Set");
//        for(String s: set3){
//            System.out.println(s);
//        }

//        String s = "the quick brown fox jumps over the lazy dog the fox";
//        String[] words = s.split(" ");
//
//        Map<String, Integer> map = new HashMap<>();
//        Map<String, Integer> map2 = new TreeMap<>();
//
//        for (String word : words) {
//            map.put(word, map.getOrDefault(word, 0) + 1);
//            map2.put(word, map2.getOrDefault(word, 0) + 1);
//        }
//        System.out.println("Map 1 (HashMap):");
//        System.out.println(map);
//        System.out.println("Map 2 (TreeMap):");
//        System.out.println(map2);
//        String maxWord = "";
//        int max = 0;
//        for(Map.Entry<String, Integer> entry : map.entrySet()) {
//            if(entry.getValue() > max) {
//                max = entry.getValue();
//                maxWord = entry.getKey();
//            }
//        }
//        System.out.println("maxWord in HashMap: " + maxWord);
//
//        max = 0;
//        maxWord = "";
//
//        for(Map.Entry<String, Integer> entry : map2.entrySet()) {
//            if(entry.getValue() > max) {
//                max = entry.getValue();
//                maxWord = entry.getKey();
//            }
//        }
//        System.out.println("maxWord in TreeMap: " + maxWord);

//        List<Integer> nums = new ArrayList<>(List.of(1, 2, 3, 4, 5, 6));
//        //fix2
//        Iterator<Integer> it = nums.iterator(); // classic: remove THROUGH the iterator
//        while (it.hasNext()) {
//            if (it.next() % 2 == 0) it.remove();
//        }
//        System.out.println(nums);

        ArrayDeque<Integer> stack =  new ArrayDeque<>();
        stack.push(1);
        stack.push(2);
        stack.push(3);
        System.out.println("Stack after pushing");
        System.out.println(stack);
        System.out.println("Stack after popping");
        System.out.println(stack.pop());
        System.out.println(stack.pop());
        System.out.println(stack.pop());

        Queue<Integer> queue = new ArrayDeque<>();
        queue.add(1);
        queue.add(2);
        queue.add(3);
        System.out.println("Queue after pushing");
        System.out.println(queue);
        System.out.println("Queue after popping");
        while(!queue.isEmpty()){
            System.out.println(queue.poll());
        }
    }
}

