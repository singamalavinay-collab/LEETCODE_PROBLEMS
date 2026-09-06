class Solution {
    public int countRotations(String s, int k) {
        int n=s.length();
        int ans=0;
        for(int i=0;i<n;i++)
        {
            String a=s.substring(i)+s.substring(0,i);
            int c=0;
            for(int j=0;j<n-1;j++)
            {
                if(a.charAt(j)==a.charAt(j+1))
                {
                    c++;
                }
            }
            if(c==k)
            {
                ans++;
            }
        }
        return ans;
        
    }
}