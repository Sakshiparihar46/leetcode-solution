class Solution {
    public List<Integer> findMinHeightTrees(int n, int[][] edges) {
        if(n==1){
            return new ArrayList<>(Arrays.asList(0));
        }
        ArrayList<ArrayList<Integer>> adj=new ArrayList<>();
        for(int i=0;i<n;i++){
            adj.add(new ArrayList<>());
        }

        for(int[] e:edges){
            int a=e[0];
            int b=e[1];
            adj.get(a).add(b);
            adj.get(b).add(a);
        }

        int degree[]=new int[n];
        Queue<Integer> q=new LinkedList<>();
        for(int i=0;i<n;i++){
            degree[i]=adj.get(i).size();
            if(degree[i]==1){
                q.add(i);
            }
        }

        int remaining=n;
        while(remaining>2){
            int size=q.size();
            remaining-=size;
            for(int i=0;i<size;i++){
                int node=q.poll();
                for(int neighbor:adj.get(node)){
                    degree[neighbor]--;
                    if(degree[neighbor]==1){
                        q.add(neighbor);
                    }
                }
            }
        }
        ArrayList<Integer> ans=new ArrayList<>();
        while(!q.isEmpty()){
            ans.add(q.poll());
        }

        return ans;
    }
}