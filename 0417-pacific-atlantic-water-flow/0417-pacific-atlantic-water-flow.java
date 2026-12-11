class Solution {
    int[][] dir={{1,0},{-1,0},{0,1},{0,-1}};
    public void dfs(int heights[][],boolean[][] vis,int r,int c){
        int n=heights.length;
        int m=heights[0].length;

        vis[r][c]=true;
        for(int[] d:dir){
            int nr=r+d[0];
            int nc=c+d[1];

            if(nr<0 || nc<0 || nr>=n || nc>=m){
                continue;
            }

            if(vis[nr][nc]){
                continue;
            }

            if(heights[r][c]<=heights[nr][nc]){
                dfs(heights,vis,nr,nc);
            }
        }
    }


    public List<List<Integer>> pacificAtlantic(int[][] heights) {
        int n=heights.length;
        int m=heights[0].length;

        boolean[][] pacific=new boolean[n][m];
        boolean[][] atlantic=new boolean[n][m];

        //pacific 
        for(int i=0;i<m;i++){
            dfs(heights,pacific,0,i);
        }
        for(int i=0;i<n;i++){
            dfs(heights,pacific,i,0);
        }

        //atlantic
        for(int i=0;i<m;i++){
            dfs(heights,atlantic,n-1,i);
        }
        for(int i=0;i<n;i++){
            dfs(heights,atlantic,i,m-1);
        }

        List<List<Integer>> ans=new ArrayList<>();
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(atlantic[i][j] && pacific[i][j]){
                    ans.add(Arrays.asList(i,j));
                }
            }
        }
        return ans;
    }
}