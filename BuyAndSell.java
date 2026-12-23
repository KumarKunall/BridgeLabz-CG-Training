import java.util.*;
public class BuyAndSell{
    public static void main(String[] args) {
        Scanner scn = new Scanner(System.in);
        System.out.println("Enter the n (no. of elements)");
        int n = scn.nextInt();
        int arr[] = new int[n];
        System.out.println("Enter the values");
        for(int i=0; i<n; i++) arr[i] = scn.nextInt();
        int min = arr[0], buyDay = -1, sellDay = -1, maxProfit = 0;
        for(int i=0; i<n; i++){
            if(arr[i] < min){
                min = arr[i];
                buyDay = i;
            }
            int profit = arr[i] - min;
            if(profit > maxProfit){
                maxProfit = profit;
                sellDay = i;
            }
        }
        if(sellDay == -1) System.out.println("No profitable Transaction");
        else{
            System.out.println("Best Trade Profit Rs " + maxProfit);
            System.out.println("Buy Price: Rs " + arr[buyDay]);
            System.out.println("Sell Price: Rs "+ arr[sellDay]);
            System.out.println("Sell Day: " + (sellDay+1));
        }
    }
}
