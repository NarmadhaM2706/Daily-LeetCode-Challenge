class Solution {
    public int minDays(int[] bloomDay, int m, int k) {
       if((long)m*k > bloomDay.length) return -1;
        int l=Integer.MAX_VALUE;
        int r=0,ans=0;
        for(int num:bloomDay){
            r=Math.max(num,r);
            l=Math.min(num,l);
        }
        while(l<=r){
            int mid=l+(r-l)/2;
            if(isPossible(mid,bloomDay,k,m))
            {
                ans=mid;
                r=mid-1;
            }
            else
            l=mid+1;
        }
        return ans;
    }
    boolean isPossible(int d,int[] arr,int k,int m){
        int flower=0;
        int bouq=0;
        for(int floDay:arr){
            if(floDay <= d){
            flower++;
                if(flower==k){
                    bouq++;
                    flower=0;
                }
            }
            else
            {
                flower=0;
            }
        }
    return bouq >= m;
}}