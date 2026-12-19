class Solution {
    public int eraseOverlapIntervals(int[][] intervals) {
        //sort intervals on the basis of endtime in increasing order
        Arrays.sort(intervals, (a, b) -> Integer.compare(a[1], b[1]));
        int index = 1, count = 0, endTime = intervals[0][1];
        while(index < intervals.length){
            if(intervals[index][0] < endTime){
                count += 1;
            }
            else {
                endTime = Math.max(endTime, intervals[index][1]);
            }
            index++;
        }
        return count;
    }
}