class Solution {
    public String firstPalindrome(String[] words) {
        int n=words.length;
        for(int i=0;i<n;i++)
        {
            String x=words[i];
            boolean found=true;
            for(int j=0;j<x.length()/2;j++)
            {
                if(x.charAt(j)!=x.charAt(x.length()-1-j))
                {
                    found=false;
                    break;
                }
            }
            if(found)
            {
                return x;
            }
        }
        return "";
              
    }
}