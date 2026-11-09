class Solution {
    public boolean uniqueOccurrences(int[] arr) {
        int n=arr.length;
        Arrays.sort(arr);
        int a[]=new int[n];
        int c=1;
        int idx=0;
        for(int i=1;i<n;i++)
        {
            if(arr[i]==arr[i-1])
            {
                c++;
            }
            else
            {
                a[idx]=c;
                idx++;
                c=1;
            }
        }
        a[idx]=c;
        idx++;
        Arrays.sort(a,0,idx);
        for(int i=1;i<idx;i++)
        {
            if(a[i]==a[i-1])
            {
                return false;
            }
        }
        return true;
        

        
    }
}