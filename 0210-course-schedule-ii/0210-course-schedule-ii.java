class Solution {
    public int[] findOrder(int numCourses, int[][] prerequisites) {
        ArrayList<ArrayList<Integer>> adj=new ArrayList<>();
        //add nodes
        for(int i=0;i<numCourses;i++){
            adj.add(new ArrayList<>());
        }

        //calculate indegree
        int[] indegree=new int[numCourses];
        for(int[] p:prerequisites){
            int a=p[0];
            int b=p[1];
            adj.get(b).add(a);
            indegree[a]++;
        }

        Queue<Integer> q=new LinkedList<>();
        for(int i=0;i<indegree.length;i++){
            if(indegree[i]==0){
                q.add(i);
            }
        }

        //BFS
        int[]ans=new int[numCourses];
        int count=0;
        while(!q.isEmpty()){
            int node =q.poll();
            ans[count]=node;
            count++;
            for(int neighbor:adj.get(node)){
                indegree[neighbor]--;
                if(indegree[neighbor]==0){
                    q.add(neighbor);
                }
            }
        }
        if(count==numCourses){
            return ans;
        }
        return new int[0];
    }
}