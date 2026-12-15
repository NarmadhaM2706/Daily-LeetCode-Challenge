class Solution {
    public int smallestDivisor(int[] nums, int threshold) {
     int l=1;
     int r=0,ans=0;
     for(int num:nums) r=Math.max(num,r);
     while(l<=r){
        int m=l+(r-l)/2;
        if(isPossible(m,nums,threshold))
        {
            ans=m;
            r=m-1;
        }
        else
         l=m+1;
     }   
     return ans;
    }
    boolean isPossible(int div,int[] nums,int threshold)
    {
        int sum=0;
        for(int ele:nums){
            sum+=Math.ceil((double)ele/div);
        }
        return sum <= threshold;
    }
}