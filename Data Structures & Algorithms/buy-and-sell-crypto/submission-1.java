class Solution {
    public int maxProfit(int[] prices) {
        
        int answer = 0;
        int[] arr = new int[2];

        arr[0] = prices[0];
        arr[1] = -1;

        for(int i : prices) {
            if(arr[0] > i) {
                int temp = arr[1] - arr[0];
                answer = Math.max(temp, answer);
                arr[0] = i;
                arr[1] = -1;
            } else if(arr[0] < i && arr[1] < i) {
                arr[1] = i;
            }
        }


        return Math.max(answer, arr[1] - arr[0]);
    }
}
