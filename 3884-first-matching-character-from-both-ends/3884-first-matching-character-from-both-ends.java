class Solution {
    public int firstMatchingIndex(String s) {
        int n=s.length();
        int k=-1;
        for(int i=0;i<n;i++)
        {
            if(s.charAt(i)==s.charAt(n-i-1))
            {
                k=i;
                break;
            }
        }
        if(k!=-1)
        {
            return k;
        }
        return k;
        
    }
}