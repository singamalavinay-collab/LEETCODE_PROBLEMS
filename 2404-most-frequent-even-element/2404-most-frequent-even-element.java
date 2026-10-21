class Solution {
    public int mostFrequentEven(int[] nums) {
        int n=nums.length;
        int maxc=0,c=1,ans=-1;
        Arrays.sort(nums);
        for(int i=0;i<n;i++)
        {
            if(i>0&&nums[i]==nums[i-1])
            {
                c++;
            }
            else
            {
                c=1;
            }
            if(nums[i]%2==0&&c>maxc)
            {
                maxc=c;
                ans=nums[i];
            }
        }
        return ans;


        
    }
}