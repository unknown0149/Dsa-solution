class Solution {
    public boolean canJump(int[] nums) {
        boolean arr[]=new boolean[nums.length];
        Arrays.fill(arr,false);

        arr[0]=true;
        for(int i=1;i<nums.length;i++)
        {
            for(int j=i-1;j>=0;j--)
            {
                if(nums[j]+j>=i)arr[i]=true;
            }
            if(!arr[i])
            return arr[i];
        }

        return arr[nums.length-1];
    }
}