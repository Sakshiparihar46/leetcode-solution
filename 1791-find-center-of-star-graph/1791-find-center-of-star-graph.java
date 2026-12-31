class Solution {
    public int findCenter(int[][] edges) {
        HashMap<Integer,Integer>map=new HashMap<>();
        if(edges[0][0]==edges[1][0] || edges[0][0]==edges[1][1]){
            return edges[0][0];
        }
        return edges[0][1];
    }
}