class Solution {
    public int countDominantElements(int[] nums) {
        int n=nums.length;
        int c1=0;
        for(int i=0;i<n;i++)
        {
            int sum=0,c2=0;
            if(i>0)
            {
                sum+=nums[i-1];
                c2++;
            }
            if(i<n-1)
            {
                sum+=nums[i+1];
                c2++;
            }
            if(c2==0||(long)nums[i]*c2>=sum)
            {
                c1++;
            }
        }
        return c1;
        
    }
}