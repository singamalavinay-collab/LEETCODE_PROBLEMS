class Solution {
    public boolean checkInclusion(String s1, String s2) {
        int n1=s1.length();
        int n2=s2.length();
        if(n1>n2)
        {
            return false;
        }
        int a1[]=new int[26];
        int a2[]=new int[26];
        for(int i=0;i<n1;i++)
        {
            a1[s1.charAt(i)-'a']++;
            a2[s2.charAt(i)-'a']++;
        }
        for(int j=n1;j<n2;j++)
        {
            if(Arrays.equals(a1,a2))
            {
                return true;
            }
            a2[s2.charAt(j)-'a']++;
            a2[s2.charAt(j-n1)-'a']--;
        }
        return Arrays.equals(a1,a2);
        
    }
}