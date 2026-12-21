import java.util.*;
public class HonorsConverter{
    public static void main(String[] args) {
        Scanner scn = new Scanner(System.in);
        System.out.println("Enter the value of m1, m2, m3");
        int m1 = scn.nextInt(), m2 = scn.nextInt(), m3 = scn.nextInt();
        double percentage = (m1 + m2 + m3)/3;
        double score = percentage/10;
        String standing = "";
        if(m1 < 40 || m2 < 40 || m3 < 40){
            standing = "Fail";
        }
        else if(m1 >= 50 && m2 >= 50 && m3 >= 50 && score >= 8.5){
            standing = "First Division with Distinction";
        }
        else if(score >= 6.0){
            standing = "First Division";
        }
        else if(score >= 4.0){
            standing = "Pass";
        }
        else{
            standing = "Fail";
        }
        System.out.println("Percentage: " + percentage + " | " + "Score: " + score+"/10" + " | " + "Standing: "+ standing);
    }
}
