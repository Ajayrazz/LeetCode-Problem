class Pair {
    int first, second;
    public Pair(int first, int second){
        this.first = first;
        this.second = second;
    }
}

class Solution {
    public int count = 0;
    public int minReorder(int n, int[][] connections) {
        List<List<Pair>> adj = new ArrayList<>();
        for(int i = 0; i < n; i++){
            adj.add(new ArrayList<>());
        }

        for(int[] edge : connections){
            adj.get(edge[0]).add(new Pair(edge[1], 1));
            adj.get(edge[1]).add(new Pair(edge[0], 0));
        }

        boolean[] visited = new boolean[n];
        Helper(0, adj, visited);
        return count;
    }

    //Helper Function
    public void Helper(int node, List<List<Pair>> adj, boolean[] visited){
        visited[node] = true;
        for(Pair neighbor : adj.get(node)){
            if(!visited[neighbor.first]){
                count += neighbor.second;
                Helper(neighbor.first, adj, visited);
            }
        }
    }
}