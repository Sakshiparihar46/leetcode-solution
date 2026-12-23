class Solution {

    public void dfs(List<List<Integer>> rooms,int i,boolean[]vis){
        vis[i]=true;
        for(int neighbor:rooms.get(i)){
            if(!vis[neighbor]){
            dfs(rooms,neighbor,vis);
        }
        }
    }
    public boolean canVisitAllRooms(List<List<Integer>> rooms) {
        boolean[] vis=new boolean[rooms.size()];
        dfs(rooms,0,vis);
        for(int i=0;i<vis.length;i++){
            if(!vis[i]){
                return false;
            }
        }
        return true;
    }
}