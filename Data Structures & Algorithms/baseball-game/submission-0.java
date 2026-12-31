class Solution {
    public int calPoints(String[] operations) {

        Stack<Integer> stack = new Stack<>();

        for(String op : operations) {
            if("C".equals(op)) {
                stack.pop();
            } else if("D".equals(op)) {
                stack.push(stack.peek() * 2);
            } else if("+".equals(op)) {
                int a = stack.pop();
                int b = stack.peek();
                stack.push(a);
                stack.push(a + b);
            } else {
                stack.push(Integer.parseInt(op));
            }
        }

        int answer = 0;
        while(!stack.isEmpty()) {
            answer += stack.pop();
        }

        return answer;
    }
}