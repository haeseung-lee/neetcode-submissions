class Solution {
    public boolean containsNearbyDuplicate(int[] nums, int k) {
        
        Map<Integer, Integer> map = new HashMap<>();

        for(int i = 0; i < nums.length; i++) {
            int idx = map.getOrDefault(nums[i], -1);
            if(idx == -1) {
                map.put(nums[i], i);
            } else if(i - idx <= k) {
                return true;
            } else {
                map.put(nums[i], i);
            }
        }
        return false;
    }
}