class Solution {
    public int lengthOfLongestSubstring(String s) {
        int answer = s.length() == 0 ? 0 : 1;

        Map<Character, Integer> map = new HashMap<>();
        int last = 0;

        for(int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            int before = map.getOrDefault(c, -1);

            if(before > -1) {
                answer = Math.max(answer, i - before);
                last = i;
            } else if(i == s.length() -1) {
                answer = Math.max(answer, (i + 1) - last);
            }

            map.put(c, i);
        }

        return answer;
    }
}
