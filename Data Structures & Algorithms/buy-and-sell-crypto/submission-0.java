class Solution {
    public int maxProfit(int[] prices) {
        int max_profit=0;
        int min=Integer.MAX_VALUE;
        for(int price:prices){
            if(price<min){
                min=price;
            }
            int profit=price-min;

            if(profit>max_profit){
                max_profit=profit;
            }

        }
        return max_profit;
    }
}
