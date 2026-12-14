class Solution {
    public int countPyramids(int[][] grid) {
        int n=grid.length;
        int m=grid[0].length;
        int c=0;
        c+=solve(n,m,grid);
        for(int i=0;i<n/2;i++){
            int temp[]=grid[n-1-i];
            grid[n-1-i]=grid[i];
            grid[i]=temp;
        }
        c+=solve(n,m,grid);
        return c;
    } 
    public static int solve(int n,int m,int grid[][]){
        int dp[][]=new int[n][m];
        int c=0;
        for(int i=n-1;i>=0;i--){
            for(int j=0;j<m;j++){
                if(grid[i][j]==1){
                    dp[i][j]=1;
                    if(i<n-1 && j>0 && j<m-1){
                        dp[i][j]=1+Math.min(dp[i+1][j-1],Math.min(dp[i+1][j],dp[i+1][j+1]));
                    }
                
                c=c+dp[i][j]-1;
                }
            }
        } return c;
    }
    
}