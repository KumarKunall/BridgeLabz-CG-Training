import java.util.*;
public class DeliveryScore{
    public static void main(String args[]){
        Scanner scn = new Scanner(System.in);
        System.out.println("Enter the item is fragile or not(true/false");
        boolean fragile = scn.nextBoolean();
        System.out.println("Enter the item is perishable or not (true/false");
        boolean perishable = scn.nextBoolean();
        System.out.println("Enter the express or not (true/false");
        boolean express = scn.nextBoolean();
        System.out.println("Enter the value of distance");
        int distance = scn.nextInt();
        int score = 0;
        if(fragile) score += 40;
        if(perishable) score += 50;
        if(express) score += 30;
        if(distance > 200) score += 20;
        String tier = "";
        if(score >= 80) tier = "Tier-1 Urgent";
        else if(score >= 40 && score < 80) tier = "Tier-2 Fast";
        else tier = "Tier-3 Standard";
        System.out.println("Priority Score: " + score +" | "+ "Tier: " + tier);
    }
}