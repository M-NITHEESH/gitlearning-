class Solution {
    public int maxProfit(int[] prices) {
        int max=0;
        int min=Integer.MAX_VALUE;
        int net=0;
        int prev=0;
        for(int i:prices){
            if(prev>i){
                net+=max;
                max=0;
                min=Integer.MAX_VALUE;

            }
            min=Math.min(min,i);
            max=Math.max(max,i-min);
            prev=i;
            
            
        }
        net+=max;
        return net;
    }
}


class Solution {
    public int maxProfit(int[] prices) {
        int p=0;
        for(int i=1;i<prices.length;i++){
            if(prices[i]>prices[i-1]){
                p+=prices[i]-prices[i-1];
            }

        }
        return p;
    }
}