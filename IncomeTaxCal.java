import java.util.*;
public class IncomeTaxCal {
    public static void main(String[] args) {
        Scanner scn = new Scanner(System.in);
        System.out.println("Enter your Income");
        double income = scn.nextDouble();
        double tax = 0;
        if(income > 300000 && income < 700001){
            tax += (income - 300000) * 0.05;
        }
        else if(income > 700000 && income < 1200001){
            tax += 400000 * 0.05;
            tax += (income - 700000) * 0.1;
        }
        else{
            tax += 400000 * 0.05;
            tax += 500000 * 0.10;
            tax += (income - 1200000) * 0.15;
        }
        double cess = tax * 0.04;
        double totalTax = tax + cess;
        double netIncome = income - totalTax;
        System.out.println("Base tax : " + tax);
        System.out.println("Cess : "+ cess);
        System.out.println("Total tax : " + totalTax);
        System.out.println("Net Income : " + netIncome);
    }
}
