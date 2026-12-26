class Solution {
    public int findTheWinner(int n, int k) {
        Deque<Integer> queue=new ArrayDeque<>();

        for(int i=1;i<=n;i++)
        {
            queue.addLast(i);
        }
        int num=1;
        while(queue.size()!=1)
        {   int rotations=(k-1)%queue.size();
            while(rotations>0)
            {
                queue.addLast(queue.removeFirst());
                rotations--;
            }
            
                queue.removeFirst();
                
            
            
        }
        return queue.removeFirst();
    }
}