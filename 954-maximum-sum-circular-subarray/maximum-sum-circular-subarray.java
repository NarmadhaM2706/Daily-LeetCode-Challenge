class Solution {
    public int maxSubarraySumCircular(int[] nums) {
       int mxs=0;
       int mns=0;
       int total=0;
       int max=nums[0];
       int min=nums[0];
       for(int i=0;i<nums.length;i++)
       {
        total+=nums[i];
       } 
       for(int i=0;i<nums.length;i++)
       {
        mxs+=nums[i];
        max=Math.max(max,mxs);
        mns+=nums[i];
        min=Math.min(min,mns);
       if(mxs<0) mxs=0;
       if(mns>0) mns=0;
       }
       if(max<0) return max;
       int sec=total-min;
       return Math.max(max,sec);
    }
}