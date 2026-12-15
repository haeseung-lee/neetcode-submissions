class Solution {
    public int[] twoSum(int[] numbers, int target) {
        int idx1 = 0;
        int idx2 = idx1 + 1;

        while(idx1 < numbers.length) {
            if(idx2 == numbers.length) {
                idx1++;
                idx2 = idx1 + 1;
                continue;
            }

            if(numbers[idx1] + numbers[idx2] == target) {
                return new int[]{numbers[idx1], numbers[idx2]};
            }
            idx2++;
        }
        return null;
    }
}
