class Solution {
    public long subArrayRanges(int[] nums) {
        long sum=0;
        for(int i=0;i<nums.length;i++)
        { PriorityQueue<Integer> minQueue=new PriorityQueue<>();
            PriorityQueue<Integer> maxQueue=new PriorityQueue<>(
                (a,b)->b-a
            );
            for(int j=i;j>=0;j--)
            {
                minQueue.offer(nums[j]);
                maxQueue.offer(nums[j]);
                sum+=maxQueue.peek()-minQueue.peek();
            }
        }

        return sum;
    }
}