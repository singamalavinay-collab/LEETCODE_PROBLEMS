class Solution {
    public int canBeTypedWords(String text, String brokenLetters) {
        char[] a =brokenLetters.toCharArray();
        String[] words=text.split(" ");
        int c=0;
        for(int i=0;i<words.length;i++)
        {
            boolean found=false;
            for(int j=0;j<a.length;j++)
            {
                if(words[i].contains(String.valueOf(a[j])))
                {
                    found=true;
                    break;
                    
                }
            }
            if(found==false)
            {
                c++;
            }
        }
        return c;

        
    }
}