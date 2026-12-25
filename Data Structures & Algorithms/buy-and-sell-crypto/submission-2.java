class Solution {
    public int maxProfit(int[] prices) {
        
        int min = prices[0];
        int answer = 0;

        for (int price : prices) {
            min = Math.min(min, price);
            answer = Math.max(answer, price - min);
        }

        return answer;
    }
}
