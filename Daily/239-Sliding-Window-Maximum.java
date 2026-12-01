class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
       
        int n=nums.length;
       // k=k/n;
        int[] ans=new int[n-k+1]; int l=0;
        if(k==1) return nums;
        if(n==0|| k==0)
        {return new int[0];}

        PriorityQueue<Integer> max=new PriorityQueue<>((o1,o2)->(o2-o1));
       for(int i=0;i<n;i++)
       {
        int start=i-k;
        if(start>=0)
        {
            max.remove(nums[start]);
        }
        max.offer(nums[i]);
        if(max.size()==k)
        {
            ans[i-k+1]=max.peek();
        }
       }
    //    {  int max=Integer.MIN_VALUE;
    //     for(int j=i;j<i+k;j++)
    //     {
    //         max=Math.max(max,nums[j]);
    //     }
    //         ans[i]=max;
    //    }
       return ans;
    }
}