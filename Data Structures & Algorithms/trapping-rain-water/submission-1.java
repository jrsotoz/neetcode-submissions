class Solution {
    public int trap(int[] height) {
        int ans = 0 ;
        int l = 0 ; 
        int r = height.length - 1 ;
        int maxLeft = 0;
        int maxRight = height[height.length - 1];
        while(l < r){
            maxRight = Math.max(maxRight, height[r]);
            maxLeft = Math.max(maxLeft, height[l]);
            ans += Math.min(maxLeft , maxRight) - (maxLeft <= maxRight ? height[l] : height[r]);
            if(height[r] >= height[l]) l++;
            else r--;
        }
        return ans;
    }
}
