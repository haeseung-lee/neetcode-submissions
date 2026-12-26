class Solution {
    public int lengthOfLongestSubstring(String s) {
        int answer = s.length() == 0 ? 0 : 1;
        boolean hasDuplicate = false;

        Map<Character, Integer> map = new HashMap<>();

        for(int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            int last = map.getOrDefault(c, -1);

            if(last > -1) {
                answer = Math.max(answer, i - last);
                hasDuplicate = true;
            } 
            map.put(c, i);
        }

        if(!hasDuplicate) {
            answer = s.length();
        }

        return answer;
    }
}
