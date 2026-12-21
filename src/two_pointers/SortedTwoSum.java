package two_pointers;

public class SortedTwoSum {

    /**
     * Returns the indexes of two distinct elements of the sorted array that add up to target,
     * or an empty array if there is no such pair.
     */
    public static int[] sortedTwoSumReturnsIndexes(int[] nums, int target) {

        var left = 0;
        var right = nums.length - 1;

        // указатели движутся навстречу, пока не встретятся: один и тот же элемент нельзя брать дважды
        while (left < right) {
            var sum = nums[left] + nums[right];
            if (sum > target) right--;
            else if (sum < target) left++;
            else return new int[]{left, right};
        }
        return new int[]{};
    }

    /**
     * Returns the values of two distinct elements of the sorted array that add up to target,
     * or an empty array if there is no such pair.
     */
    public static int[] sortedTwoSumReturnsValues(int[] nums, int target) {

        var left = 0;
        var right = nums.length - 1;

        while (left < right) {
            var sum = nums[left] + nums[right];
            if (sum > target) right--;
            else if (sum < target) left++;
            else return new int[]{nums[left], nums[right]};
        }
        return new int[]{};
    }

}
