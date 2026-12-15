class Solution {
    public int shipWithinDays(int[] weights, int days) {
       int r=0;
       int l=0;
       int ans=0;
       for(int num:weights)
       {
        if(num>l)
        {
            l=num;
        }
        r+=num;
       }
       while(l<=r)
        {
            int m=l+(r-l)/2;
            if(isPossible(m,weights,days))
            {
                ans=m;
                r=m-1;
            }
            else
            {
                l=m+1;
            }
        }
        return ans;
    }
    boolean isPossible(int capacity,int[] weights,int days)
    {
        int d=1;
        int weight=0;
        for(int product:weights){
            if(product+weight <= capacity)
            {
                weight+=product;
            }
            else
            {
                d++;
                weight=product;
            }
        }
        return d<=days;
    }
}