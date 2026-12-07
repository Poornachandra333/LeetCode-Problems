class Solution {
    public int findTheCity(int n, int[][] edges, int distanceThreshold) {
        int matrix[][] = new int[n][n];
        for(int arr[]:matrix){
            Arrays.fill(arr,Integer.MAX_VALUE);
        }
        for(int edge[]:edges){
            matrix[edge[0]][edge[1]] = edge[2];
            matrix[edge[1]][edge[0]] = edge[2];
        }

        for(int via = 0;via<n;via++){
            for(int i=0;i<n;i++){
                for(int j=0;j<n;j++){
                    if(matrix[i][via]!=Integer.MAX_VALUE && matrix[via][j]!=Integer.MAX_VALUE){
                    matrix[i][j] = Math.min(matrix[i][j],matrix[i][via]+matrix[via][j]);
                    }
                }
            }
        }
        int curr = n;
        int val = 0;
        for(int i=0;i<n;i++){
            int count = 0 ;
            for(int j=0;j<n;j++){
                if(i!=j && matrix[i][j]<=distanceThreshold){
                    count++;
                }
            }
            if(count<=curr){
                val = i;
                curr = count;
            }
        }
        return val;
        
    }
}