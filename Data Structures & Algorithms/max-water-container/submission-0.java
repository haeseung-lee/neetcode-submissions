class Solution {
    public int maxArea(int[] heights) {
        
        int answer = 0;

        int i = 0;
        int j = heights.length - 1;

        while(i < j) {
            int store = (j - i)  * Math.min(heights[i], heights[j]);
            answer = Math.max(answer, store);

            if(heights[i] > heights[j]) {
                j--;
            } else {
                i++;
            }
        }

        return answer;
    }
}
