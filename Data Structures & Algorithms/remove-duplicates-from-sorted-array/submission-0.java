class Solution {
    public int removeDuplicates(int[] nums) {
        
        //바꿔야 될 자릿수의 놈;
        //비교할 자릿수의 놈;

        int x = 0;
        int y = 1;


        while (y < nums.length) {
            if (nums[x] != nums[y]) {
                x++;
                nums[x] = nums[y];
            } 
            y++;
        }

        return x+1;
    }
}