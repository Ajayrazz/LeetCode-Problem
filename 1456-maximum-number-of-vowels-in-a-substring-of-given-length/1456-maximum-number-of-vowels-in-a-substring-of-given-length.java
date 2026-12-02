class Solution {
    public int maxVowels(String s, int k) {
        Set<Character> set = new HashSet<>();
        set.add('a'); set.add('e'); set.add('i'); set.add('o'); set.add('u');
        int left = 0, right = 0, count = 0, maxCount = 0;
        while(right < s.length()){
            if(set.contains(s.charAt(right))) count += 1;
            if(right - left + 1 >= k){
                while(right - left + 1 > k){
                    if(set.contains(s.charAt(left))) count -= 1;
                    left++;
                }
                //update maxCount
                maxCount = Math.max(maxCount, count);
            }
            right++;
        }
        return maxCount;
    }
}