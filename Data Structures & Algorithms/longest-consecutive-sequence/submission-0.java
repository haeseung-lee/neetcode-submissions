class Solution {
    public int longestConsecutive(int[] nums) {
        
        Set<Integer> set = new HashSet<>();

        for(int i : nums) {
            set.add(i);
        }
        int answer = 0;
        for(int num : set) {
            if(!set.contains(num - 1)) {
                int consecutive = 1;
                while(set.contains(num + 1)) {
                    num++;
                    consecutive++;
                }
                answer = Math.max(answer, consecutive);
            }
        }

        return answer;
    }
}
