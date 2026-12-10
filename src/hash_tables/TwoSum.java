package hash_tables;

import java.util.HashMap;

public class TwoSum {

    public static int[] twoSum(int[] nums, int target) {

        var subtrahend = new HashMap<Integer, Integer>();

        for (int i = 0; i < nums.length; i++) {
            var difference = target - nums[i];
            if(subtrahend.containsKey(difference))
                return new int[]{i, subtrahend.get(difference)};
            subtrahend.put(nums[i], i);
        }

        return new int[] {};
    }
}
