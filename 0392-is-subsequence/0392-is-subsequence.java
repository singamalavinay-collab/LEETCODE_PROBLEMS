class Solution {
    public boolean isSubsequence(String s, String t) {
        int l1=s.length();
        int l2=t.length();
        int i=0,j=0;
        while(i<l1&&j<l2)
        {
            if(t.charAt(j)==s.charAt(i))
            {
                i++;
            }
            j++;
        }
        if(i==l1)
        {
            return true;
        }
        return false;

        
    }
}