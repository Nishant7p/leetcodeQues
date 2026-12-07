class Solution {
    public int nearestExit(char[][] maze, int[] entrance) {
        int[][] dir={{1,0},{-1,0},{0,1},{0,-1}};
        int[][] vis=new int[maze.length][maze[0].length];
        int ch=0;
        vis[entrance[0]][entrance[1]] = 1;


        Queue<Integer[]> q=new LinkedList<>();
        q.add(new Integer[]{entrance[0],entrance[1]});
        int ans=0;

        while(!q.isEmpty()){
            int s=q.size();
            for(int i=0;i<s;i++){
                Integer[] cur=q.poll();
                int r=cur[0];
                int c=cur[1];

                for(int[] d:dir){
                    int n_r=r+d[0];
                    int n_c=c+d[1];
                    if(n_r>=0&&n_c>=0&&n_r<maze.length&&n_c<maze[0].length&&maze[n_r][n_c]=='.'&&vis[n_r][n_c]==0){
                        if(n_r == 0 || n_c == 0 || n_r == maze.length-1 || n_c == maze[0].length-1){                ch=1;
                            return ++ans;
                        }
                        vis[n_r][n_c]=1;
                        q.add(new Integer[] {n_r,n_c});


                    }
                }

             
            }
            ans++;
           
            
            
        }
     
        return -1;
        

        
    }
}