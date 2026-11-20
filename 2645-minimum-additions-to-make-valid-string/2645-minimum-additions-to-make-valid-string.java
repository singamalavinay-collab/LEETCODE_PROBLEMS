class Solution {
    public int addMinimum(String word) {
        int n=word.length();
        int i=0,c=0;
        while(i<n)
        {
            if(word.charAt(i)=='a')
            {
                i++;
            }
            else
            {
                c++;
            }
            if(i<n&&word.charAt(i)=='b')
            {
                i++;
            }
            else
            {
                c++;
            }
            if(i<n&&word.charAt(i)=='c')
            {
                i++;
            }
            else
            {
                c++;
            }

        }
        return c;
        
    }
}