class Solution {
    public List<Integer> eventualSafeNodes(int[][] graph) {
        ArrayList<ArrayList<Integer>> rev=new ArrayList<>();
        for(int i=0;i<graph.length;i++){
            rev.add(new ArrayList<>());
        }
        int[] outdegree=new int[graph.length];
        for(int i=0;i<graph.length;i++){
            outdegree[i]=graph[i].length;
            for(int neighbor:graph[i]){
                rev.get(neighbor).add(i);
            }
        }
        Queue<Integer> q=new LinkedList<>();
        for(int i=0;i<graph.length;i++){
            if(outdegree[i]==0){
                q.add(i);
            }
        }

        List<Integer> ans=new ArrayList<>();
        while(!q.isEmpty()){
            int current=q.poll();
            ans.add(current);
            for(int neighbor:rev.get(current)){
                outdegree[neighbor]--;
                if(outdegree[neighbor]==0){
                    q.add(neighbor);
                }
            }
        }
        Collections.sort(ans);
        return ans;
    }
}