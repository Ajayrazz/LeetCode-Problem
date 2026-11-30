class Solution {
    public int compress(char[] chars) {
        if(chars == null || chars.length == 0) return 0;
        StringBuilder sb = new StringBuilder();
        int i = 0, j = 0;
        while(i < chars.length && j < chars.length){
            char ch = chars[i];
            int count = 0;
            while(j < chars.length && chars[j] == ch){
                count++;
                j++;
            }
            //add to sb
            sb.append(ch);
            if(count > 1){
                sb.append(count);
            }
            i = j;
        }

        for(int k = 0; k < sb.length(); k++){
            chars[k] = sb.charAt(k);
        }

        return sb.length();
    }
}