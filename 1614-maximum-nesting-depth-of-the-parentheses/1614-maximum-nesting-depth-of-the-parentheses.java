class Solution {
    public int maxDepth(String s) {
        int n=s.length();
        int max=0,dep=0;
        for(int i=0;i<n;i++)
        {
            if(s.charAt(i)=='(')
            {
                dep++;
                if(dep>max)
                {
                    max=dep;
                }
            }
            else if(s.charAt(i)==')')
            {
                dep--;
            }
        }
        return max;
        
    }
}