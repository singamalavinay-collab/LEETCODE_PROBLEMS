class Solution {
    public List<Integer> selfDividingNumbers(int left, int right) {
        ArrayList<Integer>ans=new ArrayList<>();
        for(int i=left;i<=right;i++)
        {
            int x=i;
            boolean found=true;
            while(x!=0)
            {
                int y=x%10;
                if(y==0||i%y!=0)
                {
                    found=false;
                    break;
                }
                x=x/10;
            }
            if(found==true)
            {
                ans.add(i);
            }
        }
        return ans;
        
    }
}