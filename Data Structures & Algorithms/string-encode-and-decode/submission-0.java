class Solution {

    public String encode(List<String> strs) {

        StringBuilder sb = new StringBuilder();

        for(String s : strs) {
            sb.append(s.length()).append("#").append(s);
        }

        return sb.toString();
    }

    public List<String> decode(String str) {

        List<String> result = new ArrayList<>();
        int idx = 0;
        StringBuilder sb = new StringBuilder();

        while(idx < str.length()) {
            char c = str.charAt(idx);
            if(c == '#') {
                int len = Integer.parseInt(sb.toString());
                String s = str.substring(++idx, idx + len);
                result.add(s);
                idx += len;
                sb.setLength(0);
            } else {
                sb.append(c);
                idx++;
            }
        }

        return result;
    }
}
