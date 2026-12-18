import java.util.*;
public class question_3 {
    public static void main(String[] args) {
        Scanner scn = new Scanner(System.in);
        System.out.println("Enter day");
        int day = scn.nextInt();
        System.out.println("Enter Month");
        int month = scn.nextInt();
        System.out.println("Enter Year");
        int year = scn.nextInt();

        int days = 0;
        if(month == 2){
            if(year%400 == 0 || (year%4 == 0 && year%100 != 0)){
                days = 29;
            }else{
                days = 28;
            }
        }else if(month == 4 || month == 6 || month == 9 || month == 11) days = 30;
        else days = 31;
        if(day < days) day++;
        else{
            day = 1;
            if(month == 12){
                month = 1;
                year++;
            }
            else{
                month++;
            }
        }
        System.out.println("Next Date: " + day +"-" + month + "-" + year);
    }
}
