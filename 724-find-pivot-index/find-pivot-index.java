class Solution {
    public int pivotIndex(int[] nums) {
       int total=0;
       int l=0;
       for(int num:nums)
       {
        total+=num;
       }
       for(int i=0;i<nums.length;i++)
       {
        int r=total-l-nums[i];
        if(l==r)
        {
            return i;
        }
        l+=nums[i];
       }
       return -1;
    }
}