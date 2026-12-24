class Solution {
    public boolean containsNearbyDuplicate(int[] nums, int k) {
        
        int i = 0;
        int j = i + k;
        int idx = 0;

        while(i < j) {
            if(j >= nums.length) {
                i = 0;
                j = i + k + --idx; 
            } else {
                if(nums[i] == nums[j]) {
                    return true;
                }
                i++;
                j++;
            }
        }

        return false;
    }
}