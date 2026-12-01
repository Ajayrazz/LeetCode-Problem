class Solution {
    public int largestAltitude(int[] gain) {
        int high = gain[0];
        int sum = gain[0];
        for(int i = 1; i < gain.length; i++){
            sum += gain[i];
            high = Math.max(high, sum);
        }

        return high < 0 ? 0 : high;
    }
}