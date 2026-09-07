class Solution {
    public int distinctSubseqII(String s) {
        int n=s.length();
        int []arr=new int [26];
        int mod = 1000000007;
        for(int i=0;i<n;i++)
        {
            char ch=s.charAt(i);
            int sum=1;
            for(int j=0;j<26;j++)
            {
                sum=(sum+arr[j])%mod;
            }
            arr[ch-'a']=sum;

        } 
        int ans=0;
        for(int i=0;i<26;i++)
        {
            ans=(ans+arr[i])%mod;
        }
        return ans;
    }
}