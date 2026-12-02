class Solution {
    public String removeStars(String s) {
        if(s == null || s.length() == 0) return s;
        StringBuilder sb = new StringBuilder();
        for(char ch : s.toCharArray()){
            if(ch == '*'){
                if(sb.length() == 0) return "";
                sb.deleteCharAt(sb.length() - 1);
            }
            else {
                sb.append(ch);
            }
        }

        return sb.toString();
    }
}