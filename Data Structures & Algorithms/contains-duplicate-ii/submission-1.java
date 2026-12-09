class Solution {
    public boolean containsNearbyDuplicate(int[] nums, int k) {
        Map<Integer, Integer> map = new HashMap<>();
        int[] index = new int[nums.length];
        for(int i = 0 ; i < nums.length ; i++){
            if(!map.isEmpty() && map.containsKey(nums[i])){
                if(i - map.get(nums[i]) <= k) return true;
                
            }
            map.put(nums[i], i);
        }
        return false;
    }
}