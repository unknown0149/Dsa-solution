class Solution {
    public int removeDuplicates(int[] nums) {
        int []expected=new int[nums.length];
        int k=fn(nums,expected);
        for(int i=0;i<k;i++)
        {
            nums[i]=expected[i];
        }
        return k;

    }
    public int fn(int [] nums,int arr[])
    {
        int k=1;
        int i=1;
        int j=1;
        arr[0]=nums[0];
        while(i<nums.length)
        {
            if(nums[i-1]==nums[i])i++;
            else
            {   arr[j++]=nums[i];
                k++;
                i++;
            }

        }
        return k;
    }
}