class Solution {
    public List<Integer> spiralOrder(int[][] matrix) {
        List<Integer> result = new ArrayList<>();
        int n = matrix.length, m = matrix[0].length;
        int startRow = 0, endRow = n - 1, startCol = 0, endCol = m - 1;

        while(startRow <= endRow && startCol <= endCol){
            for(int j = startCol; j <= endCol; j++){
                result.add(matrix[startRow][j]);
            }

            for(int i = startRow + 1; i <= endRow; i++){
                result.add(matrix[i][endCol]);
            }

            for(int j = endCol - 1; j >= startCol; j--){
                if(startRow == endRow) continue;
                result.add(matrix[endRow][j]);
            }

            for(int i = endRow - 1; i > startRow; i--){
                if(startCol == endCol) continue;
                result.add(matrix[i][startCol]);
            }

            startRow++;
            endRow--;
            startCol++;
            endCol--;
        }

        return result;
    }
}