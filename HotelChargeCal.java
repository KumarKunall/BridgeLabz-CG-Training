import java.util.*;
public class HotelChargeCal{
    public static void main(String[] args) {
        Scanner scn = new Scanner(System.in);
        System.out.println("Enter Room Type (S-Standard, D-Deluxe, U-Suite)");
        String room = scn.next();
        System.out.println("Enter no. of night stays");
        int nights = scn.nextInt();
        System.out.println("Enter is it peak season(true or false)");
        boolean peak = scn.nextBoolean();
        System.out.println("Enter is it weekend stay (true or false)");
        boolean weekend = scn.nextBoolean();
        System.out.println("Enter want to add optional breakfast (true or false)");
        boolean breakFast = scn.nextBoolean();
        double rate = 0;
        if(room.charAt(0) == 'S') rate = 2500;
        else if(room.charAt(0) == 'D') rate = 4000;
        else rate = 7000;
        if(peak) rate = rate + rate*0.25;
        if(weekend) rate += 500;
        if(breakFast) rate += 350;
        double totalCost = rate*nights;
        System.out.println("One Night Rate: " + rate);
        System.out.println("Total Charge: " + totalCost);
    }
}