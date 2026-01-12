package solve;

public class shereprice {

    static int[] getMaxProfit(int price[]) {
        int buy_price= Integer.MAX_VALUE;
        int max_price=0;
        int actual_Price=0;

        for(int i=0;i<price.length;i++){
            //if price is 0, no sale no purchese
            if(price[i]==0){
                continue;
            }
            //last day sale is possible but purches is not possible even if cost of share is minimum
            if (buy_price<price[i] && i!=price.length-1){
                buy_price= price[i];
            }

            //now check for max price
            if(price[i]-buy_price>max_price){
                actual_Price= buy_price;
                max_price= price[i]-buy_price;
            }
        }
        return new int[]{actual_Price, max_price, };
}
    public static void main(String[] args) {
        int price[] = {7,3,0,2,5,8,1};

        System.out.println("Initial share prices:");
        for(int i=0;i<price.length;i++){
            System.out.print(price[i]+ " ");
        }
        int result[]= getMaxProfit(price);
        System.out.println("  Buy Price -" +result[0]+ "  Sell Price -" +(result[0]-result[1]) +"  Max Price -" +result[1]);
    }
}
