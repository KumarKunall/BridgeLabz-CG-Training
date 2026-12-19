import java.util.*;
public class IncomeApproval{
    public static void main(String[] args) {
        Scanner scn = new Scanner(System.in);
        System.out.println("Enter Credit Score");
        int creditScore = scn.nextInt();
        System.out.println("Enter Income");
        int income = scn.nextInt();
        System.out.println("Enter Debt Ratio");
        int debtRatio = scn.nextInt();
        if(creditScore < 600) System.out.println("Rejected");
        else if(creditScore >= 600 && creditScore <= 749 && debtRatio <= 35 && income >= 400000){
            System.out.println("Approved (Standard 11.5%)");
        }
        else if(creditScore >= 750 && debtRatio <= 40){
            System.out.println("Approved (Prime 9.0%)");
        }else{
            System.out.println("Manual Review");
        }
    }
}
