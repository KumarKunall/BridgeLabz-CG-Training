import java.util.*;
public class question_4 {
    public static void main(String[] args) {
        Scanner scn = new Scanner(System.in);
        System.out.println("Enter hour");
        int hour = scn.nextInt();
        System.out.println("Enter minute");
        int minute = scn.nextInt();
        double hourAngle = (hour % 12) * 30 + minute * 0.5;
        double minuteAngle = minute * 6;
        double angle = Math.abs(hourAngle - minuteAngle);
        if (angle > 180) {
            angle = 360 - angle;
        }
        System.out.println("Smaller Hand Angle at "+ hour + ":" + minute + "-"+ angle + " degrees");
    }
}