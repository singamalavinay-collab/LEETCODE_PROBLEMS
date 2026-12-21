class Solution {
    public int duplicateNumbersXOR(int[] nums) {
        int n=nums.length;
        ArrayList<Integer> ans=new ArrayList<>();
        Arrays.sort(nums);
        for(int i=1;i<n;i++)
        {
            if(nums[i]==nums[i-1])
            {
                ans.add(nums[i]);
            }
        }
        int xor=0;
        for(int i=0;i<ans.size();i++)
        {
            xor=xor^ans.get(i);
        }
        return xor;
    }
}