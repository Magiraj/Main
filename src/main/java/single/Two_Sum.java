package single;

import java.util.HashMap;
import java.util.Map;

public class Two_Sum {

    public static void main(String[] args) {
        int[] nums = {2, 7, 11, 15};
        int target = 19;
        boolean found = false;
        Map<Integer, Integer> map = new HashMap<>();

        for (int i = 0; i < nums.length; i++) {
            int diff = target - nums[i];
            if (map.containsKey(diff)) {
                System.out.println(map.get(diff) + ", " + i);
                found=true;
                return;
            }
            map.put(nums[i], i);
        }
        if(!found)
        {
            System.out.println("Not found the target value:  "+ target);
        }
    }
}
