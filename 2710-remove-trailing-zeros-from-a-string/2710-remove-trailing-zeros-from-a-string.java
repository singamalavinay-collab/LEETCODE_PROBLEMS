class Solution {
    public String removeTrailingZeros(String num) {
        int l=num.length();
        while(l>0&&num.charAt(l-1)=='0')
        {
            l--;
        }
        return num.substring(0,l);
        
    }
}