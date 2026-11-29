class Solution {
    public int sumSubarrayMins(int[] arr) {
        if(arr == null || arr.length == 0) return 0;
        int[] pse = findPSE(arr);
        int[] nse = findNSE(arr);

        long total = 0;
        long mod = (long) 1e9 + 7;

        for(int i = 0; i < arr.length; i++){
            long left = i - pse[i];
            long right = nse[i] - i;

            long contribution = (left * right) % mod;
            contribution = (contribution * arr[i]) % mod;
            //update total
            total = (total + contribution) % mod;
        }

        return (int) total;
    }


    //findPSE function
    public int[] findPSE(int[] arr){
        int n = arr.length;
        Stack<Integer> stack = new Stack<>();
        int[] result = new int[n];
        for(int i = 0; i < n; i++){
            while(!stack.isEmpty() && arr[stack.peek()] >= arr[i]){
                stack.pop();
            }

            result[i] = stack.isEmpty() ? -1 : stack.peek();
            stack.push(i);
        }

        return result;
    }

    //findNSE function
    public int[] findNSE(int[] arr){
        int n = arr.length;
        int[] result = new int[n];
        Stack<Integer> stack = new Stack<>();
        for(int i = n - 1; i >= 0; i--){
            while(!stack.isEmpty() && arr[stack.peek()] > arr[i]){
                stack.pop();
            }

            result[i] = stack.isEmpty() ? n : stack.peek();
            stack.push(i);
        }

        return result;
    }
}