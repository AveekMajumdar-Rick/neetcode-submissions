class Solution {
    public int maxArea(int[] heights) {
        int maxArea = 0;
        int n = heights.length;
        int low = 0;
        int high = n-1;

        while (low < high) {
            maxArea = Math.max(maxArea, Math.min(heights[high], heights[low]) * (high - low) );
            if (heights[low] < heights[high]) {
                low++;
            }else {
                high--;
            }
        }

        return maxArea;
    }
}
