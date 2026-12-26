class Solution {
    public int findTheWinner(int n, int k) {
        Deque<Integer> queue=new ArrayDeque<>();

        for(int i=1;i<=n;i++)
        {
            queue.addLast(i);
        }
        int num=1;
        while(queue.size()!=1)
        {
            while(num<k)
            {
                queue.addLast(queue.removeFirst());
                num++;
            }
            if(num==k)
            {
                queue.removeFirst();
                num=1;
            }
            
        }
        return queue.removeFirst();
    }
}