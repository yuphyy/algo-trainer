package two_pointers;

public class LargestContainer {

    public static int getLargestContainer(int[] heights){

        var left = 0;
        var right = heights.length - 1;
        var maxLevelOfWater = 0;

        while (left < right){
            var currentLevelOfWater = Math.min(heights[left], heights[right]) * (right - left);
            maxLevelOfWater = Math.max(maxLevelOfWater, currentLevelOfWater);

            if(heights[left] < heights[right])
                left++;
            else if (heights[right] < heights[left])
                right--;
            else {
                left++;
                right--;
            }
        }


        return maxLevelOfWater;
    }
}
