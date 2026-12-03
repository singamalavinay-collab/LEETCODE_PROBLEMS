class Solution {
    public int passwordStrength(String password) {
        int n=password.length();
        String ans="";
        int c=0,i=0,j=0;
        for( i=0;i<n;i++)
        {
            char ch=password.charAt(i);
            if(ans.indexOf(ch)==-1)
            {
                ans=ans+ch;
            }
        }
        for(j=0;j<ans.length();j++)
        {
            char x=ans.charAt(j);
            if(x>='a'&&x<='z')
            {
                c=c+1;

            }
            else if(x>='A'&&x<='Z')
            {
                c=c+2;
            }
            else if(x>='0'&&x<='9')
            {
                c=c+3;
            }
            else
            {
                c=c+5;
            }
        }
        return c;
    }
}