class Solution {
    public int[][] merge(int[][] intervals) {
        //sort intervals on the basis of the start time
        Arrays.sort(intervals, (a, b) -> Integer.compare(a[0], b[0]));
        List<int[]> result = new ArrayList<>();
        int index = 0;
        
        while(index < intervals.length){
            int startTime = intervals[index][0];
            int endTime = intervals[index][1];

            while(index + 1 < intervals.length && intervals[index + 1][0] <= endTime){
                index++;
                endTime = Math.max(endTime, intervals[index][1]);
            }

            //add to result
            result.add(new int[]{startTime, endTime});
            index++;
        }

        return result.toArray(new int[result.size()][]);
    }
}