class Solution {
    public int findTheWinner(int n, int k) {
        ArrayList<Integer> list=new ArrayList<>();

        for(int i=0;i<n;i++)
        {
            list.add(i+1);
        }
        int i=0;
        int num=1;
        while(list.size()!=1)
        {i=i%list.size();
            if(num==k)
            {
                list.remove(i);
                num=1;
            }
            else{num++;
            
            
            i++;}
        }

        return list.get(0);
    }
}