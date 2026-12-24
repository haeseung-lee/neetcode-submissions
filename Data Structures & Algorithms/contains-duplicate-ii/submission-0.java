class Solution {
    public boolean containsNearbyDuplicate(int[] nums, int k) {
        
        for(int i = 0; i < nums.length - k; i++) {
            int j = i + k;
            if(nums[i] == nums[j]) {
                return true;
            }
        }

        return false;
    }
}