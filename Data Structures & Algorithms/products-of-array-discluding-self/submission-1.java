class Solution {
    public int[] productExceptSelf(int[] nums) {
        
        int zeroCount = 0;
        int product = 1;

        for(int i : nums) {
            if(i == 0) {
                zeroCount++;
                continue;
            }
            product *= i;
        }

        int n = nums.length;
        int[] result = new int[n];
        if(n == zeroCount) {
            product = 0;
        }
        
        for(int i = 0; i < n; i++) {
            int num = nums[i];
            if(zeroCount > 0) {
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
