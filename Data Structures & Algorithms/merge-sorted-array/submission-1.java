class Solution {
    public void merge(int[] nums1, int m, int[] nums2, int n) {
        
        int idx1 = m - 1;
        int idx2 = n - 1;
        int idx = n + m - 1;

        while(idx1 > -1 && idx2 > -1) {
            int num1 = nums1[idx1];
            int num2 = nums2[idx2];

            if(num1 > num2) {
                nums1[idx] = num1;
                idx1--;
            } else {
                nums1[idx] = num2;
                idx2--;
            }
            idx--;
        }

        if(idx1 == -1) {
            for(int i = 0; i <= idx2; i++) {
                nums1[i] = nums2[i];
            }
        }

    }
}