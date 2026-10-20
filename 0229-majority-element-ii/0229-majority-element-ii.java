class Solution {
    public List<Integer> majorityElement(int[] nums) {
        int n=nums.length;
        int c=1;
        int x=n/3;
        ArrayList<Integer>ans=new ArrayList<>();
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
            if(c>x&&!ans.contains(nums[i]))
            {
                
                    ans.add(nums[i]);
                
            }
        }
        return ans;
        


        
    }
}