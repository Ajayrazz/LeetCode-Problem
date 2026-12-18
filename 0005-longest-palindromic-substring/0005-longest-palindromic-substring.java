class Solution {
    public String longestPalindrome(String s) {
        if(s == null || s.length() == 0) return s;
        String ans = "";
        for(int i = 0; i < s.length(); i++){
            String odd = expandAlongRadius(s, i, i);
            String even = expandAlongRadius(s, i, i + 1);
            if(odd.length() > ans.length()) ans = odd;
            if(even.length() > ans.length()) ans = even;
        }
        return ans;
    }

    //expandAlongRadius function
    public String expandAlongRadius(String s, int left, int right){
        while(left >= 0 && right < s.length()){
            if(s.charAt(left) != s.charAt(right)) break;
            left--;
            right++;
        }
        return s.substring(left + 1, right);
    }
}