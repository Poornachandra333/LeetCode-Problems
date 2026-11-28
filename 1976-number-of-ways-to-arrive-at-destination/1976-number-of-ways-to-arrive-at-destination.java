class Solution {
    public int countPaths(int n, int[][] roads) {
        List<List<int[]>>list = new ArrayList<>();
        for(int i=0;i<n;i++){
            list.add(new ArrayList<>());
        }
        for(int arr[]:roads){
            list.get(arr[0]).add(new int[]{arr[1],arr[2]});
            list.get(arr[1]).add(new int[]{arr[0],arr[2]});
        }
        PriorityQueue<long[]>pq = new PriorityQueue<>((a,b)->Long.compare(a[1],b[1])); 
        long distance[] = new long[n];
        Arrays.fill(distance,Long.MAX_VALUE);
        distance[0]=0;
        int count[] = new int[n];
        count[0] = 1;
        pq.add(new long[]{0,0});
        while(!pq.isEmpty()){
            long ar[] = pq.poll();
            int src = (int)ar[0];
            long d = ar[1];
            if(d>distance[src]){
                continue;
            }

            for(int[] li:list.get(src)){
                int neighbour = li[0];
                int takingDistance = li[1];
                if(d+takingDistance<distance[neighbour]){
                    distance[neighbour] = d+takingDistance;
                    pq.add(new long[]{neighbour,distance[neighbour]});
                    count[neighbour] = count[src];
                }
                else if(d+takingDistance == distance[neighbour]){
                    count[neighbour] = (count[neighbour]+count[src])%((int)(Math.pow(10,9)+7));
                }
            }
        }
        return count[n-1];
    }
}