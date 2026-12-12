class Solution {
    Boolean arr[];
    public boolean canJump(int[] nums) {
        arr=new Boolean[nums.length];
        return rec(nums,0);
    }
    public boolean rec(int nums[],int i)
    {
        
        if(i>=nums.length-1) return true;
        if(arr[i]!=null) return arr[i];
        for(int j=1;j<=nums[i];j++)
    
        {
            if(rec(nums,j+i)) return arr[i]=true;
        }
        return arr[i]=false;


    }
}