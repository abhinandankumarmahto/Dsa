lass Solution {
    public int coinChange(int[] coins, int amount) //
    {
        int [] amt= new int [amount+1];
        // Arrays.fill(amt,amount+1);
        for(int i=0;i<amt.length;i++)//[12,12,12,12,]
        {
            amt[i]=amount+1;
        }
        amt[0]=0;
        for(int i=1;i<=amount;i++)
        /*
         1
        ,2
        ,3
        ,4
        ,5
        ,6
        ,7
        ,8
        ,9
        ,10
        ,11 
        rupeess*/
        {
             for(int j=0;j<coins.length;j++)//1,2,5
             {
                if(i>=coins[j])//i=2,
                {                       //12  ,     1+am[1-2=1]
                    amt[i]=Math.min(amt[i],1+amt[i-coins[j]]);
                }
             }
        } 
        if(amt[amount]<amount+1)
        {
            return amt[amount];
        }   
        return -1;
    }
}
