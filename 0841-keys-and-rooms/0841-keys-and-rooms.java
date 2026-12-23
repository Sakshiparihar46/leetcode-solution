class Solution {

    public void dfs(ArrayList<ArrayList<Integer>> adj,int i,boolean[]vis){
        vis[i]=true;
        for(int neighbor:adj.get(i)){
        if(!vis[neighbor]){
            dfs(adj,neighbor,vis);
        }
        }
    }
    public boolean canVisitAllRooms(List<List<Integer>> rooms) {
        ArrayList<ArrayList<Integer>> adj=new ArrayList<>();
        for(int i=0;i<rooms.size();i++){
            adj.add(new ArrayList<>());
            for(int neighbor:rooms.get(i)){
                adj.get(i).add(neighbor);
            }
        }
        boolean[] vis=new boolean[rooms.size()];
        dfs(adj,0,vis);
        for(int i=0;i<vis.length;i++){
            if(!vis[i]){
                return false;
            }
        }
        return true;
    }
}