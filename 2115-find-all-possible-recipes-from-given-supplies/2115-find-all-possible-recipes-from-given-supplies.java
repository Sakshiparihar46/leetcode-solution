class Solution {
    public List<String> findAllRecipes(String[] recipes, List<List<String>> ingredients, String[] supplies) {
        int n=ingredients.size();
        HashMap<String,List<String>> adj=new HashMap<>();
        HashMap<String,Integer> indegree=new HashMap<>();
        for(int i=0;i<recipes.length;i++){
            String recipe=recipes[i];
            indegree.put(recipe,ingredients.get(i).size());
            for(String ingredient:ingredients.get(i)){
                if(!adj.containsKey(ingredient)){
                    adj.put(ingredient,new ArrayList<>());
                }
                adj.get(ingredient).add(recipe);
            }

        }
            List<String> ans=new ArrayList<>();
            Queue<String> q=new LinkedList<>();
            for(String supply:supplies){
                q.add(supply);
            }

            while(!q.isEmpty()){
                String current=q.poll();
                if(adj.containsKey(current)){
                    for(String neighbor:adj.get(current)){
                        indegree.put(neighbor,indegree.get(neighbor)-1);
                        if(indegree.get(neighbor)==0){
                            ans.add(neighbor);
                            q.add(neighbor);
                        }
                    }
                }
            }
        return ans;
    }
}