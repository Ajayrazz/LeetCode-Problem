class Solution {
    public String reverseVowels(String s) {
        if(s == null || s.length() == 0) return s;
        StringBuilder sb = new StringBuilder(s);
        int i = 0, j = s.length() - 1;
        while(i < j){
            if(!isVowel(s.charAt(i))){
                i++;
            }
            else if(!isVowel(s.charAt(j))){
                j--;
            }
            else {
                char ch = s.charAt(i);
                sb.setCharAt(i, s.charAt(j));
                sb.setCharAt(j, ch);
                i++;
                j--;
            }
        }

        return sb.toString();
    }

    //isVowel function
    public boolean isVowel(char ch){
        return ch == 'a' || ch == 'A' || ch == 'e' || ch == 'E' || ch == 'i' || ch == 'I' || ch == 'o' || ch == 'O' || ch == 'u' || ch == 'U';
    }
}