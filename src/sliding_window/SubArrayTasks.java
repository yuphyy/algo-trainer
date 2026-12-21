package sliding_window;

import java.util.HashSet;
import java.util.Set;

public class SubArrayTasks {

    public static int maxSumOfSubArray(int[] nums, int k) {

        int maxSum = 0;
        int windowSum = 0;

        for (int i = 0; i < k; i++) {
            windowSum += nums[i];
        }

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

    public static int minSubArrayLen(int[] nums, int target) {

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

        return minLength;
    }
}
