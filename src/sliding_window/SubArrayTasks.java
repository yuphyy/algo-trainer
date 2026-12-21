package sliding_window;

import java.util.HashSet;
import java.util.Set;

public class SubArrayTasks {

    /**
     * Returns the maximum sum of a subarray of length k.
     */
    public static int maxSumOfSubArray(int[] nums, int k) {

        if (k < 1 || k > nums.length) {
            throw new IllegalArgumentException("k must be in range [1, " + nums.length + "], but was " + k);
        }

        int windowSum = 0;

        for (int i = 0; i < k; i++) {
            windowSum += nums[i];
        }

        // первое окно уже кандидат в ответ: важно для отрицательных чисел и для k == nums.length
        int maxSum = windowSum;

        for (int i = k; i < nums.length; i++) {
            windowSum += nums[i] - nums[i - k];
            maxSum = Math.max(windowSum, maxSum);
        }


        return maxSum;
    }

    public static int lengthOfLongestSubstring(String s) {

        Set<Character> windowChars = new HashSet<>();

        int maxLength = 0;
        int left = 0;

        for (int right = 0; right < s.length(); right++) {
            var currentChar = s.charAt(right);

            while (windowChars.contains(currentChar)){
                windowChars.remove(s.charAt(left));
                left++;
            }

            windowChars.add(currentChar);
            maxLength = Math.max(maxLength, right - left + 1);
        }

        return maxLength;
    }

    /**
     * Returns the length of the shortest subarray whose sum is at least target,
     * or 0 if there is no such subarray.
     * Precondition: all numbers are positive (the window is shrunk only while its sum is large enough).
     */
    public static int minSubArrayLen(int[] nums, int target) {

        if (target < 1) {
            throw new IllegalArgumentException("target must be >= 1, but was " + target);
        }

        var left = 0;
        var minLength = Integer.MAX_VALUE;
        var windowSum = 0;

        for (int right = 0; right < nums.length; right++) {

            windowSum += nums[right];

            while (windowSum >= target){
                int windowLength = right - left + 1;
                minLength = Math.min(minLength, windowLength);
                windowSum -= nums[left];
                left++;
            }
        }

        // если подходящего подмассива нет - возвращаем 0, а не Integer.MAX_VALUE
        return minLength == Integer.MAX_VALUE ? 0 : minLength;
    }
}
