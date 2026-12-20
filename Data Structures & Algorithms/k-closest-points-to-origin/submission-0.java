class Solution {
    public int[][] kClosest(int[][] points, int k) {
        PriorityQueue<int[]> pq = new PriorityQueue<>(
            (int[] a, int[] b) -> {
                int x1 = a[0];
                int y1 = a[1];
                int x2 = b[0];
                int y2 = b[1];

                int dist1 = x1*x1 + y1*y1;
                int dist2 = x2*x2 + y2*y2;

                return Integer.compare(dist1,dist2);
            }
        );

        for(int i=0;i<points.length;i++){
            pq.offer(points[i]);
        }

        int[][] result = new int[k][2];
        int index=0;
        while(k>0){
            int[] out = pq.poll();
            result[index++]=out;
            k--;
        }
        return result;
    }
}
