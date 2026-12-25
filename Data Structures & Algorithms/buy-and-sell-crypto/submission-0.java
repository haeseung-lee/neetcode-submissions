class Solution {
    public int maxProfit(int[] prices) {
        
        int answer = 0;
        int[] arr = new int[2];

        arr[0] = prices[0];
        arr[1] = -1;

        for(int i : prices) {
                if(arr[0] > i) {
                arr[0] = i;
                arr[1] = -1;
            } else if(arr[0] < i && arr[1] < i) {
                arr[1] = i;
            }
        }

        if(arr[1] == -1) {
            answer = 0;
        } else {
            answer = arr[1] - arr[0];
        }

        return answer;
    }
}
