class Solution {
    public int differenceOfSum(int[] nums) {
        int sum=0; int sum2=0;
        for(int i=0;i<nums.length;i++)
        {
            sum2+=nums[i];
        }
        for(int i=0;i<nums.length;i++)
        {
            if(nums[i]>9)
            {
                int s=nums[i];
                while(nums[i]>0)
                {
                    sum+=nums[i]%10;
                    nums[i]=nums[i]/10;
                }
            }
            sum+=nums[i];
        }
      return sum2-sum;   
    }
}