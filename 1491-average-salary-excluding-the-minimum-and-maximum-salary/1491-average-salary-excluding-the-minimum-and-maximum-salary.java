class Solution {
    public double average(int[] salary) {
        int n=salary.length;
        int max=salary[0];
        int min=salary[0];
        int sum=0;
        for(int i=0;i<n;i++)
        {
            if(salary[i]>max)
            {
                max=salary[i];
            }
            if(salary[i]<min)
            {
                min=salary[i];
            }
            sum+=salary[i];
        }
        int x=sum-(min+max);
        return (double)x/(n-2);
        
    }
}