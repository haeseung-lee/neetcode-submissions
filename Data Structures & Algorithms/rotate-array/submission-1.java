class Solution {
    public void rotate(int[] nums, int k) {
        for(int i = 0; i < nums.length / 2; i++) {
            int j = nums.length - i - 1;
            int temp = nums[j];
            nums[j] = nums[i];
            nums[i] = temp;
        }

        for(int i = 0; i < k / 2; i++) {
            int j = k - i - 1;
            int temp = nums[i];
            nums[i] = nums[j];
            nums[j] = temp;
        }

        for(int i = k; i < nums.length - k / 2; i++) {
            int j = nums.length - i + k - 1;
            int temp = nums[i];
            nums[i] = nums[j];
            nums[j] = temp;
        }
    }
}