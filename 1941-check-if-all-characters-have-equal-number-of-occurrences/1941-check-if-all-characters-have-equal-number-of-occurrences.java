class Solution {
    public boolean areOccurrencesEqual(String s) {
        char[] arr=s.toCharArray();
        Arrays.sort(arr);
        int c=1;
        int ans=0;
        for(int i=1;i<arr.length;i++)
        {
            if(arr[i]==arr[i-1])
            {
                c++;
            }
            else
            {
                if(ans==0)
                {
                    ans=c;
                }
                else if(ans!=c)
                {
                    return false;
                }
                c=1;
            }
        }
        if(ans==0)
        {
            ans=c;

        }
        else if(ans!=c)
        {
            return false;
        }
        return true;
        

        
    }
}