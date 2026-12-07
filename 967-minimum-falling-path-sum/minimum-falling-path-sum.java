class Solution {
    
    public static int[][] dp;

    public static int min(int[] arr){
        int r=Integer.MAX_VALUE;
        for(int i=0;i<arr.length;i++){
            // if (arr[i]!=-1)
            r=Math.min(r,arr[i]);
        }
        return r;
    }
    
    public static void disp(int[] arr){
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }
        System.out.print("\n");
    }

    public static int bt(int[][] arr,int i,int j){
        if(i<0 || j<0 || i>=arr.length || j>=arr[0].length){
            return Integer.MAX_VALUE;
        }
        if (i==arr.length-1){
            return dp[i][j]=arr[i][j];
        }

        if(dp[i][j]!=Integer.MAX_VALUE){
            // System.out.print(".");
            return dp[i][j];
        }
        else{
            int[] temp=new int[]{bt(arr,i+1,j),bt(arr,i+1,j-1),bt(arr,i+1,j+1)};
            // disp(temp);
            return dp[i][j]=arr[i][j]+min(temp);
        }
    }

    public int minFallingPathSum(int[][] matrix) {
        dp=new int[matrix.length][matrix[0].length];
        
        for(int i=0;i<matrix.length;i++){
            Arrays.fill(dp[i],Integer.MAX_VALUE);
        }
        
        for(int i=0;i<matrix[0].length;i++){
            bt(matrix,0,i);
        }

        for(int i=0;i<matrix.length;i++){
        disp(dp[0]);}

        return min(dp[0]);
    }
}