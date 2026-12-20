class Solution {
    public boolean dfs(ArrayList<ArrayList<Integer>>adj, int source,int destination,boolean[] vis){
        if(source==destination){
            return true;
        }
        vis[source]=true;
        for(int neighbor:adj.get(source)){
            if(!vis[neighbor] && dfs(adj,neighbor,destination,vis)){
                return true;
            }
        }
        return false;
    }
    public boolean validPath(int n, int[][] edges, int source, int destination) {
        ArrayList<ArrayList<Integer>> adj=new ArrayList<>();
        for(int i=0;i<n;i++){
            adj.add(new ArrayList<>());
        }

        for(int i=0;i<edges.length;i++){
            int a=edges[i][0];
            int b=edges[i][1];
            adj.get(a).add(b);
            adj.get(b).add(a);
        }

        boolean[] vis=new boolean[n];
        return dfs(adj,source,destination,vis); 
    }
}