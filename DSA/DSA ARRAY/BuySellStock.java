
public class BuySellStock {

    public static void StockProfit(int stock[]){
        int buyPrice=Integer.MAX_VALUE;
        int MaxProfit=0;

        for(int i=0; i<stock.length; i++){
            if(buyPrice<stock[i]){
                int profit= stock[i]-buyPrice;
                MaxProfit=Math.max(MaxProfit, profit);
            }
            else{
                buyPrice=stock[i];
            }
        }
        System.err.println("Maxprofit = "+MaxProfit);
    }

    public static void main(String[] args) {
        int stock[]={7,1,5,3,6,4};
        StockProfit(stock);

        
    }
    
}
