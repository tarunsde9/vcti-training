class BFS {
    public ArrayList<Integer> bfs(ArrayList<ArrayList<Integer>> adj) {
        // code here
        
        ArrayList<Integer> ans = new ArrayList<>();
        int n = adj.size();
        int[] vis = new int[n];
        Queue<Integer> q = new LinkedList<>();
        q.add(0);
        vis[0] = 1;
        
        while(!q.isEmpty()) {
            int num = q.poll();
            ans.add(num);
            for(int it: adj.get(num)) {
                if(vis[it] == 0)
                    q.add(it);
                vis[it] = 1;
            }
        }
        return ans;
    }
}
