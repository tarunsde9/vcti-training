class DFS {
    public ArrayList<Integer> dfs(ArrayList<ArrayList<Integer>> adj) {
        // code here
        int n = adj.size();
        int[] vis = new int[n];
        ArrayList<Integer> ans = new ArrayList<>();
        solve(adj, vis, ans, 0);
        return ans;
    }
    
    private void solve(ArrayList<ArrayList<Integer>> adj, int[] vis, ArrayList<Integer> ans, int i) {
        
        vis[i] = 1;
        ans.add(i);
        for(int it: adj.get(i)) {
            if(vis[it] == 0)
                solve(adj, vis, ans, it);
        }  
    }
}
