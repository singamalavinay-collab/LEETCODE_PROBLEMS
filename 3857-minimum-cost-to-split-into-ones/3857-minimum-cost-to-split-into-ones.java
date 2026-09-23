class Solution {
    public int minCost(int n) {
        int c=0;
        for(int i=n-1;i>=1;i--)
        {
            c+=i;
        }
        return c;
        
    }
}