class Solution {
    public int longestNonRepeatingSubstring(String s) {
        Map<Character, Integer> hm = new HashMap<>();
        int left = 0;
        int maxLen = 0;

        for(int i = 0; i < s.length(); i++){
            char curr = s.charAt(i);

            if(hm.containsKey(curr) && hm.get(curr) >= left){
                left = hm.get(curr) + 1;
            }
            hm.put(curr, i);
            maxLen = Math.max(maxLen, i - left + 1);
        }
        return maxLen;
    }
}
