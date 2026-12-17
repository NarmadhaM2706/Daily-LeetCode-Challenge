class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int l=1;
        int r=0;
        int ans=0;
        for(int n:piles)
        r=Math.max(r,n);
        //int min=Integer.MAX_VALUE;
        while(l<=r){
            int m= l+(r-l)/2;
            if(isPossible(piles,h,m))
            {
                ans=m;
                r=m-1;
            }
            else 
               l=m+1;
        }
        return ans;
    }
    public boolean isPossible(int[]piles,int h,int m)
    {   
        long hr=0;
         for(int ele:piles)
             {
                if(ele<m)
                 hr++;
                else
                hr+=(long)Math.ceil((double)ele/m);
             }
             return hr <= h;
    }
}