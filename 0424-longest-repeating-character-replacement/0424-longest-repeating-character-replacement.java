class Solution {
    public int characterReplacement(String s, int k) {
        int n=s.length();
        int i=0, maxlen=0, maxfreq=0;
        int freq[]=new int[26];
        for(int j=0;j<n;j++)
        {
            char ch=s.charAt(j);
            freq[ch-'A']++;
            maxfreq=Math.max(maxfreq,freq[ch-'A']);
            while((j-i+1)-maxfreq>k)
            {
                freq[s.charAt(i)-'A']--;
                i++;
            }
            maxlen=Math.max(maxlen,j-i+1);
        }
        return maxlen;
        
    }
}