class Solution {
    public int[] productExceptSelf(int[] nums) {
        int left_prefix[]=new int[nums.length+1];
        int right_prefix[]=new int[nums.length+1];
        //Arrays.fill(left_prefix,1);
        //   Arrays.fill(right_prefix,1);
        left_prefix[0]=nums[0];
        right_prefix[nums.length-1]=nums[nums.length-1];
        for(int i=1;i<nums.length;i++)
        {
            left_prefix[i]=left_prefix[i-1]*nums[i];
        }
       // right_prefix[nums.length-1]=nums[nums.length-1];
        for(int i=nums.length-2;i>=0;i--)
        {
            right_prefix[i]=right_prefix[i+1]*nums[i];
        }
        int r[]=new int[nums.length];
        for(int i=0;i<nums.length;i++)
        if(i==0)
        r[i]=right_prefix[1];
        else if(i==nums.length-1)
        r[i]=left_prefix[nums.length-2];
        else
        r[i]=left_prefix[i-1]*right_prefix[i+1];
         return r;
    }
}  
