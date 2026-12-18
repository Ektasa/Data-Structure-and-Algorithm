class Solution {
    public int largestSumAfterKNegations(int[] nums, int k) {
        int sum=0;
        PriorityQueue<Integer> pq=new PriorityQueue<>();

        for(int x:nums){pq.add(x);}
        while(k-->0){
            pq.add(-pq.poll());
        }
        while(pq.size()>0)
        {
            sum+=pq.poll();

        }
        return sum;
        
    }
}