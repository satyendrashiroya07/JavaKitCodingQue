import java.util.*;

public class Target {

    public static int[] twoSum(int[] nums, int target) {
        Map<Integer, Integer> map = new HashMap<>();

        for(int i = 0; i<nums.length; i++){
            int con = target - nums[i];
            if(map.containsKey(con)){
                return new int[] {i, map.get(con)};
            }
            map.put(nums[i], i);
        }
        return null;

    }

    public static void main(String args[]) {
        int[] nums = {2,4,5,8,9};
        System.out.println(Arrays.toString(twoSum(nums, 7)));

    }
}

