class Solution {
    public int maxProfit(int[] prices){
        int l=0;
        int r=prices.length-1;
        int minPrice=prices[0];
        int maxProfit=0;
        if(prices.length<2||prices==null)
        {
            return 0;
        }
        for(int i=0;i<prices.length;i++)
        {
            int currentPrice=prices[i];
            if(minPrice>currentPrice)
            {
                minPrice=currentPrice;
            }
            else
            {
                int profit=currentPrice-minPrice;
                if(profit>maxProfit){
                maxProfit=profit;}
            }
        }
        return maxProfit;
    }
    
}
