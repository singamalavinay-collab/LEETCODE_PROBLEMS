class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int n=words.length;
        String ans="";
        boolean f=false;
        for(int i=0;i<n;i++)
        {
            ans=ans+words[i];
            if(ans.equals(s))
            {
                f=true;
                break;
            }
        }
        return f;
        
    }
}