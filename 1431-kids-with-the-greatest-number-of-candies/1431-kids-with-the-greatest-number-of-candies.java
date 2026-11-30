class Solution {
    public List<Boolean> kidsWithCandies(int[] candies, int extraCandies) {
        if(candies == null || candies.length == 0) return new ArrayList<>();
        int maxVal = candies[0];
        for(int c : candies){
            maxVal = Math.max(maxVal, c);
        }

        List<Boolean> result = new ArrayList<>();
        for(int i = 0; i < candies.length; i++){
            if(candies[i] + extraCandies >= maxVal){
                result.add(true);
            }
            else {
                result.add(false);
            }
        }

        return result;
    }
}