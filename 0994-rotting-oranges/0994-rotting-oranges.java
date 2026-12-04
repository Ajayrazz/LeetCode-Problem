class Solution {
    public int orangesRotting(int[][] grid) {
        int n = grid.length, m = grid[0].length;
        Queue<int[]> queue = new LinkedList<>();
        int freshCount = 0;
        for(int i = 0; i < n; i++){
            for(int j = 0; j < m; j++){
                if(grid[i][j] == 2){
                    queue.add(new int[]{i, j});
                }
                if(grid[i][j] != 0){
                    freshCount += 1;
                }
            }
        }

        if(freshCount == 0) return 0;
        int count = 0, minCount = 0;
        int[] dx = {1, 0, 0, -1};
        int[] dy = {0, -1, 1, 0};

        while(!queue.isEmpty()){
            int size = queue.size();
            count += size;
            for(int i = 0; i < size; i++){
                int[] point = queue.poll();
                for(int index = 0; index < 4; index++){
                    int nRow = point[0] + dx[index];
                    int nCol = point[1] + dy[index];

                    if(nRow < 0 || nCol < 0 || nRow >= n || nCol >= m || grid[nRow][nCol] == 0 || grid[nRow][nCol] == 2){
                        continue;
                    }

                    grid[nRow][nCol] = 2;
                    queue.add(new int[]{nRow, nCol});
                }
            }

            //if queue is not empty
            if(!queue.isEmpty()){
                minCount += 1;
            }
        }

        return freshCount == count ? minCount : -1;
    }
}