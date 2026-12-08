class Solution {
    public int maxArea(int[] heights) {
        int maxArea = 0;
        int n = heights.length;
        int l = 0 ; 
        int r = n - 1;

        while(l < r){
            int temp = Math.min(heights[l], heights[r]) * (r - l);
            maxArea = Math.max(maxArea, temp);
            if(heights[r] > heights[l]) l++;
            else r--;
        }

        return maxArea;
    }
}
