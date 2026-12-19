import java.util.*;
public class ThermostatModeSel{
    public static void main(String[] args) {
        Scanner scn = new Scanner(System.in);
        System.out.println("Enter the season (S-summer, W-Winter)");
        String season = scn.next();
        System.out.println("Enter the temperature");
        int temperature = scn.nextInt();
        String mode = "";
        if(season.charAt(0) == 'S'){
            if(temperature < 23) mode = "fan cool";
            else if(temperature >= 23 && temperature <=28) mode = "Eco Cool";
            else mode = "High Cool"; 
        }
        else{
            if(temperature < 16) mode = "High heat";
            else if(temperature >= 16 && temperature <= 22) mode = "Eco Heat";
            else mode = "Fan Only";
        }
        System.out.println("Season: "+ season + " | " + "Temperature: "+ temperature +" -> " + "Mode: " + mode);
    }
}