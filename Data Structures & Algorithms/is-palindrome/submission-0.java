class Solution {
    public boolean isPalindrome(String s) {


        int start = 0; 
        int end = s.length() - 1;

        while(start != end || start < end) {
            char a = s.charAt(start);
            char b = s.charAt(end);

            if(!Character.isAlphabetic(a) && !Character.isDigit(a)) {
                start++;
            } else if(!Character.isAlphabetic(b) && !Character.isDigit(b)) {
                end--;
            } else if(Character.toLowerCase(a) != Character.toLowerCase(b)) {
                return false;
            } else {
                start++;
                end--;
            }
        }

        return true;
    }
}
