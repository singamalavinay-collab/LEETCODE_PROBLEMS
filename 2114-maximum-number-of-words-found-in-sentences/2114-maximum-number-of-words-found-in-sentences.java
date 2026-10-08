class Solution {
    public int mostWordsFound(String[] sentences) {
        int n=sentences.length;
        int c=0;
        for(int i=0;i<n;i++)
        {
            String[] x=sentences[i].split(" ");
            int l=x.length;
            if(l>c)
            {
                c=l;
                
            }
        
        }
        return c;
        
    }
}