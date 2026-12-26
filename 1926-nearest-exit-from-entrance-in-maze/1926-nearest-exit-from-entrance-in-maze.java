class Solution {
    public int nearestExit(char[][] maze, int[] entrance) {
        int n = maze.length, m = maze[0].length;
        boolean[][] visited = new boolean[n][m];
        Queue<int[]> queue = new LinkedList<>();
        queue.add(new int[]{entrance[0], entrance[1], 0});
        visited[entrance[0]][entrance[1]] = true;
        int[] dx = {1, 0, 0, -1};
        int[] dy = {0, -1, 1, 0};

        while(!queue.isEmpty()){
            int row = queue.peek()[0];
            int col = queue.peek()[1];
            int step = queue.peek()[2];
            queue.poll();

            for(int index = 0; index < 4; index++){
                int nRow = row + dx[index];
                int nCol = col + dy[index];

                //invalid case
                if(nRow < 0 || nRow >= n || nCol < 0 || nCol >= m || maze[nRow][nCol] == '+' || visited[nRow][nCol]){
                    continue;
                }

                //border
                if(nRow == 0 || nRow == n - 1 || nCol == 0 || nCol == m - 1){
                    return step + 1;
                }

                visited[nRow][nCol] = true;
                queue.add(new int[]{nRow, nCol, step + 1});
            }
        }
        return -1;
    }
}