import java.util.*;
public class ArrivalTimeCal {
    public static void main(String[] args) {
        Scanner scn = new Scanner(System.in);
        System.out.println("Enter the value of hours");
        int hour = scn.nextInt();
        System.out.println("Enter the value of min");
        int min = scn.nextInt();
        System.out.println("Enter the value of duration of journey");
        int duration = scn.nextInt();
        int total = hour * 60 + min + duration;
        int days = total / 1440;
        int remain = total % 1440;
        int hr = remain / 60;
        int mn = remain % 60;
        System.out.printf("Arrival Time: %02d:%02d (+%d day)%n", hr, mn, days);
    }
}