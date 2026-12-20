class Solution {
    public int lastStoneWeight(int[] stones) {
        PriorityQueue<Integer> pq = new PriorityQueue<>(Collections.reverseOrder());
        for(int i=0;i<stones.length;i++){
            pq.offer(stones[i]);
        }

        while(pq.size()>1){
            int y=pq.poll();
            int x=pq.poll();
            System.out.println("value of Y:"+y+" value of x:"+x);
            if(x==y){
                continue;
            }
            pq.offer(y-x);
        }
        return pq.size()==1?pq.poll():0;
    }
}
