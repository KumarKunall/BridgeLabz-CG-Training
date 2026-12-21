import java.util.*;
public class WaterUsage{
    public static void main(String args[]){
        Scanner scn = new Scanner(System.in);
        System.out.println("Enter the value of usage");
        int usage = scn.nextInt();
        double charge = 0, levy = 0, total = 0;
        if(usage > 0){
            charge +=  Math.min(usage, 20) * 15;
        }
        if(usage > 20){
            charge += Math.min(usage - 20, 30) * 28;
        }
        if(usage > 50){
            charge += (usage - 50) * 42;
        }
        if (usage < 15) {
            charge -= 100;
        }
        else if (usage > 60) {
            levy = charge * 0.12;
        }
        total = charge + levy;
        System.out.println("Usage Charge: Rs "+ charge + " | Levy : Rs " + levy + " | Total: Rs "+ total);
    }
}
