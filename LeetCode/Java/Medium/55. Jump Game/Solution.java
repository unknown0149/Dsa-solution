class Solution {
    public boolean canJump(int[] nums) {
        return rec(nums,0);
    }
    public boolean rec(int nums[],int i)
    {
        
        if(i>=nums.length-1) return true;

        for(int j=1;j<=nums[i];j++)
    
        {
            if(rec(nums,j+i)) return true;
        }
        return false;


    }
}