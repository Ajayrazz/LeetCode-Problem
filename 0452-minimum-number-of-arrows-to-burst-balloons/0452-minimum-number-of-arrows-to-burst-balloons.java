class Solution {
    public int findMinArrowShots(int[][] points) {
        //sort points on the basis of end time in increasing order
        Arrays.sort(points, (a, b) -> Integer.compare(a[1], b[1]));
        int index = 1, count = 1, end = points[0][1];
        while(index < points.length){
            if(points[index][0] > end){
                count += 1;
                end = points[index][1];
            }
            else {
                end = Math.min(end, points[index][1]);
            }
            index++;
        }
        return count;
    }
}