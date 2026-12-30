class Solution {
    public boolean isValid(String s) {
        
        Stack<Character> stack = new Stack<>();

        for(char c : s.toCharArray()) {

            if(stack.isEmpty()) {
                stack.push(c);
            } else {
                char c1 = stack.peek();

                if(c1 == '(' && c == ')') {
                    stack.pop();
                } else if(c1 == '{' && c == '}') {
                    stack.pop();
                } else if(c1 == '[' && c == ']') {
                    stack.pop();
                } else {
                    stack.push(c);
                }
            }
        }

        return stack.isEmpty();
    }
}
