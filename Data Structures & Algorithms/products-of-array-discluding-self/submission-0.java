class Solution {
    public int[] productExceptSelf(int[] nums) {
        
        boolean hasZero = false;
        int product = 1;

        for(int i : nums) {
            if(i == 0) {
                hasZero = true;
                continue;
            }
            product *= i;
        }

        int n = nums.length;
        int[] result = new int[n];
        
        for(int i = 0; i < n; i++) {
            int num = nums[i];
            if(hasZero) {
                if(num == 0) {
                    result[i] = product;
                } else {
                    result[i] = 0;
                }
            } else {
                result[i] = product / num;
            }
        }

        return result;
    }
}  
