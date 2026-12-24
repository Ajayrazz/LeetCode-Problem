class Solution {
    public int equalPairs(int[][] grid) {
        if(grid == null || grid.length == 0) return 0;
        Map<String, Integer> map = new HashMap<>();
        int count = 0;
        
        for(int i = 0; i < grid.length; i++){
            String str = Arrays.toString(grid[i]);
            map.put(str, map.getOrDefault(str, 0) + 1);
        }

        for(int j = 0; j < grid[0].length; j++){
            int[] arr = new int[grid.length];
            for(int i = 0; i < grid.length; i++){
                arr[i] = grid[i][j];
            }
            String str = Arrays.toString(arr);
            count += map.getOrDefault(str, 0);
        }

        return count;
    }
}