class Solution {
    public List<Integer> getRow(int rowIndex) {
        int n = rowIndex + 1;
        List<List<Integer>> result = new ArrayList<>();
        for(int i = 0; i < n; i++){
            List<Integer> temp = new ArrayList<>();
            temp.add(1);
            for(int j = 1; j < i; j++){
                int value = result.get(i - 1).get(j - 1) + result.get(i - 1).get(j);
                temp.add(value);
            }
            if(i > 0){
                temp.add(1);
            }
            //add to result
            result.add(new ArrayList<>(temp));
        }

        return result.get(rowIndex);
    }
}