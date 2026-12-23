class Solution {
    public int maxProfit(int[] prices) {
        int n=prices.length;
        int lp=Integer.MAX_VALUE;
        int mp=0,cp=0;

        for(int i=0;i<n;i++)
        {
            if(prices[i]<lp)
            {
                lp=prices[i];
            }
            if(lp<prices[i])
            {
                cp=prices[i]-lp;
            }
            if(cp>mp)
            {
                mp=cp;
            }
        }
      return mp;
    }
}