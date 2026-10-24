class Solution {
    public int countSeniors(String[] details) {
        int n=details.length;
        int c=0;
        for(int i=0;i<n;i++)
        {
            String x= details[i];
            int a=(x.charAt(11)-'0')*10;
            int b=x.charAt(12)-'0';
            int age=a+b;
            if(age>60)
            {
                c++;
            }

             
        }
        return c;
        
    }
}