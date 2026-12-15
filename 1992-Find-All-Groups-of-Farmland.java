class Solution {
    public void dfs(int r,int c,int[][] vis,int[][] dir,int[][] arr,int[] x ){

        vis[r][c]=1;
        x[0]=Math.min(x[0],r);
        x[1]=Math.min(x[1],c);
        x[2]=Math.max(x[2],r);
        x[3]=Math.max(x[3],c);

        for(int[] d:dir){
            int n_r=d[0]+r;
            int n_c=d[1]+c;

            if(n_r>=0&&n_r<vis.length&&n_c>=0&&n_c<vis[0].length&&vis[n_r][n_c]==0&&arr[n_r][n_c]==1){
                dfs(n_r,n_c,vis,dir,arr,x);
            }

        }







    }
    public int[][] findFarmland(int[][] arr) {
        int m=arr.length;
        int n=arr[0].length;


        ArrayList<int[]> lis=new ArrayList<>();

        int[][] vis=new int[m][n];



        int[][] dir={{1,0},{0,1},{-1,0},{0,-1}};


        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if(vis[i][j]==0&&arr[i][j]==1){
                    int[] x={Integer.MAX_VALUE,Integer.MAX_VALUE,Integer.MIN_VALUE,Integer.MIN_VALUE};



                    dfs(i,j,vis,dir,arr,x);
                    
                    lis.add(x);
                    


                }
            }
        }

      















          int[][] ans=new int[lis.size()][4];
          for(int i=0;i<lis.size();i++){
            ans[i]=lis.get(i);

          }


          return ans;

        
    }
}