import java.util.*;
public class FreightChargeCal {
    public static void main(String[] args) {
        Scanner scn = new Scanner(System.in);
        System.out.println("Enter zone (N/E/W/S)");
        String zone = scn.next();
        System.out.println("Enter weight");
        double weight = scn.nextDouble();
        System.out.println("Is Cargo hazardous (Y/N)");
        String hazardous = scn.next();
        System.out.println("Is priority (Y/N)");
        String priority = scn.next();
        double rate = 0;
        if(zone.charAt(0) == 'N') rate = 12;
        else if(zone.charAt(0) == 'S') rate = 15;
        else if(zone.charAt(0) == 'E') rate = 18;
        else if(zone.charAt(0) == 'W') rate = 14;
        double baseCharge = weight * rate;
        double heavyFee = 0;
        double hazardFee = 0;
        if(weight > 50) heavyFee = baseCharge * 0.1;
        if(hazardous.charAt(0) == 'Y') hazardFee = 500;
        double total = baseCharge + heavyFee + hazardFee;
        if(priority.charAt(0) == 'Y') total = total * 1.25;
        System.out.println("Base charge : " + baseCharge);
        System.out.println("Heavy Fee : "+ heavyFee);
        System.out.println("Hazard fee : "+ hazardFee);
        System.out.println("Total with Priority : " + total);
    }
}
