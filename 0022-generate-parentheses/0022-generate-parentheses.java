class Solution {
    public List<String> generateParenthesis(int n) {
        if(n == 0) return new ArrayList<>();
        List<String> result = new ArrayList<>();
        Helper(0, 0, n, result, "");
        return result;
    }

    //Helper Function
    public void Helper(int openP, int closeP, int n, List<String> result, String current){
        //base case
        if(current.length() == 2 * n){
            result.add(current);
            return;
        }

        if(openP < n){
            Helper(openP + 1, closeP, n, result, current + "(");
        }

        if(closeP < openP){
            Helper(openP, closeP + 1, n, result, current + ")");
        }
    }
}