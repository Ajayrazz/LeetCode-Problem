class Solution {
    public int lengthOfLongestSubstring(String s) {
        if(s == null || s.length() == 0) return 0;
        int left = 0, right = 0, maxLen = 0;
        Set<Character> set = new HashSet<>();
        while(right < s.length()){
            if(!set.contains(s.charAt(right))){
                set.add(s.charAt(right));
                maxLen = Math.max(maxLen, set.size());
                right++;
            }
            else {
                while(s.charAt(left) != s.charAt(right)){
                    set.remove(s.charAt(left));
                    left++;
                }

                set.remove(s.charAt(left));
                maxLen = Math.max(maxLen, set.size());
                left++;
            }
        }
        return maxLen;
    }
}