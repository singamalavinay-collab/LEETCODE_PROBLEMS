class Solution {
    public int isWinner(int[] player1, int[] player2) {
        int n1=player1.length;
        int n2=player2.length;
        int sum1=0,sum2=0;
        for(int i=0;i<n1;i++)
        {
            if(i>0&&player1[i-1]==10||i>1&&player1[i-2]==10)
            {
                sum1+=player1[i]*2;

            }
            else
            {
                sum1+=player1[i];
            }
        }
        for(int i=0;i<n2;i++)
        {
            if(i>0&&player2[i-1]==10||i>1&&player2[i-2]==10)
            {
                sum2+=player2[i]*2;
            }
            else
            {
                sum2+=player2[i];
            }
        }
        if(sum1>sum2)
        {
            return 1;
        }
        if(sum2>sum1)
        {
            return 2;
        }
        return 0;
        
        
    }
}