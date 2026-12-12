class Solution {
    public int takeCharacters(String s, int k) {
        int freq[]=new int[3];
        
        for(int i=0;i<s.length();i++)
        {
            char ch=s.charAt(i);
            freq[ch-'a']++;
        }
        if(freq[0]<k||freq[1]<k||freq[2]<k) return -1;
        int j=0;
        int i=0;
        int max=-1;
        while(j<s.length())
        {
            char ch=s.charAt(j);
            freq[ch-'a']--;
            while(freq[ch-'a']<k)
            {
                char chr=s.charAt(i);
                freq[chr-'a']++;
                i++;
            }
            max=Math.max(max,j-i+1);
            j++;
        }

        int ans=s.length()-max;
        
        return ans;
    }
}