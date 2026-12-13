class Solution {
    public String replaceDigits(String s) {
        int l=s.length();
        StringBuilder sb=new StringBuilder(s);
        for(int i=1;i<l;i+=2)
        {
            int n=s.charAt(i)-'0';
            char ch=(char)(s.charAt(i-1)+n);
            sb.setCharAt(i,ch);
        }
        return sb.toString();


        
    }
}