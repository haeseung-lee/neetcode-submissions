class Solution {
    public List<Integer> majorityElement(int[] nums) {
        List<Integer> list = new ArrayList<>();

        Map<Integer, Integer> map = new HashMap<>();

        int n = nums.length;
        for(int i = 0; i < n; i++) {
            int cnt = map.getOrDefault(nums[i], 0) + 1;

            if(cnt == n / 3 + 1) {
                list.add(nums[i]);
            }

            map.put(nums[i], cnt);
        }

        return list;
    }
}