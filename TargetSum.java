import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class TargetSum {
    public static void main(String[] args){

        int[] arr = {34,45,56,11,56,23};
        int t = 34;
        Map<Integer,Integer> map = new HashMap<>();
        for(int i = 0; i<arr.length;i++){
            int c = t-arr[i];
            if(map.containsKey(c)){
                System.out.println("The Number is: "+arr[i]+" And "+ c);
                System.out.println("The Index is: "+ map.get(c)+ " And "+ i);
                System.out.println(Arrays.toString(new int[]{map.get(c), i}));
            }
            map.put(arr[i],i);
        }
    }
}
