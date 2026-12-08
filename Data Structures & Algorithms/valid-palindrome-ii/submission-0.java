class Solution {
    public boolean validPalindrome(String s) {
        
        int x = 0;
        int y = s.length() - 1;
        while (x < y) {
            if (s.charAt(x) != s.charAt(y)) {
                return isPalindrome(s, x + 1, y) || isPalindrome(s, x, y - 1);
            }

            x++;
            y--;
        }

        return true;
    }

    private boolean isPalindrome(String s, int x, int y) {
        while (x < y) {
            if (s.charAt(x) != s.charAt(y)) {
                return false;
            }

            x++;
            y--;
        }
        return true;
    }
}