import java.text.Collator;
import java.util.*;
import java.util.stream.Collectors;

public class ReduceArray {

    static int reduceArray1(int n, int a[]){
        PriorityQueue<Integer> maxHeap = new PriorityQueue<>(Collections.reverseOrder());
        for(int i: a){
            maxHeap.offer(i);
        }
        while(maxHeap.size()!=1){
            int x = maxHeap.poll();
            int y = maxHeap.poll();
            maxHeap.offer(Math.abs(x-y));
        }
        return maxHeap.peek();
    }

    public static int dis(int[] arr){
        return Math.toIntExact(Arrays.stream(arr).boxed().distinct().count());
    }

    static Object[] mostFrequent(String s) {

        Map.Entry<Character, Long> best = s.chars()
                .mapToObj(c -> (char) c)
                .collect(Collectors.groupingBy(c -> c, Collectors.counting()))
                .entrySet().stream()
                .max((e1, e2) -> {
                    int cmp = Long.compare(e2.getValue(), e1.getValue());// higher frequency first a , Z
                    if (cmp != 0) return cmp;
                    return Character.compare(e1.getKey(), e2.getKey());  // lower ASCII first on tie
                })
                .get();

        System.out.println("Char: "+best.getKey() + " , "+"  Value: "+best.getValue());

        return new Object[]{best.getKey(), best.getValue()};
    }

    public static void main(String[] args){
        ReduceArray dt = new ReduceArray();
        int[] arr = {2, 1, 11, 13, 7};
        System.out.println(dt.reduceArray1(5,arr));

        System.out.println(dt.mostFrequent("aaZ").toString());
    }

}
