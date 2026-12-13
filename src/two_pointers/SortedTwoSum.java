package two_pointers;

public class SortedTwoSum {

    public static int[] sortedTwoSumReturnsIndexes(int[] nums, int target) {

        var left = 0;
        var right = nums.length - 1;

        for (int i = 0; i < nums.length; i++) {
            var sum = nums[left] + nums[right];
            if (sum > target) right--;
            else if (sum < target) left++;
            else return new int[]{left, right};
        }
        return new int[]{};
    }

    public static int[] sortedTwoSumReturnsValues(int[] nums, int target) {

        var left = 0;
        var right = nums.length - 1;

        for (int i = 0; i < nums.length; i++) {
            var sum = nums[left] + nums[right];
            if (sum > target) right--;
            else if (sum < target) left++;
            else return new int[]{nums[left], nums[right]};
        }
        return new int[]{};
    }

}
