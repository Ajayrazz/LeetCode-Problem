class Solution {
    public boolean canVisitAllRooms(List<List<Integer>> rooms) {
        int n = rooms.size();
        boolean[] visited = new boolean[n];
        visited[0] = true;
        Queue<Integer> queue = new LinkedList<>();
        queue.add(0);

        while(!queue.isEmpty()){
            int size = queue.size();
            for(int i = 0; i < size; i++){
                int node = queue.poll();
                for(int neighbor : rooms.get(node)){
                    if(!visited[neighbor]){
                        visited[neighbor] = true;
                        queue.add(neighbor);
                    }
                }
            }
        }

        for(int i = 0; i < n; i++){
            if(!visited[i]) return false;
        }

        return true;
    }
}