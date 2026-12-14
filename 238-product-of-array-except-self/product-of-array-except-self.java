class Solution {
    public int[] productExceptSelf(int[] nums) {
        int pro=1;
        int zero=0;
        for(int i=0;i<nums.length;i++)
        {
           if(nums[i]!=0) pro*=nums[i];
            else zero++;
        }
        if(zero >1)
         return new int[nums.length];
        for(int i=0;i<nums.length;i++)
        {
           if(zero ==1)
           
           {
            if(nums[i] ==0)
            {
                nums[i]=pro;
            }
            else
            {
                nums[i]=0;
            }
           }
           else
           {
           nums[i]=pro/nums[i];
            
           }
        }
        return nums;
    }
}