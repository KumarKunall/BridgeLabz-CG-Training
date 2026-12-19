import java.util.*;
public class QuadraticRoots{
    public static void main(String args[]){
        Scanner scn = new Scanner(System.in);
        System.out.println("Enter the value of a");
        double a = scn.nextInt();
        System.out.println("Enter the value of b");
        double b = scn.nextInt();
        System.out.println("Enter the value of c");
        double c = scn.nextInt();
        if(a == 0) System.out.println("No Real roots");
        double discriminant = b*b - 4*a*c;
        System.out.println("Discriminant: " + discriminant);
        if(discriminant > 0){
            double r1 = (-b + Math.sqrt(discriminant))/ (2*a);
            double r2 = (-b - Math.sqrt(discriminant))/ (2*a);
            System.out.println("Nature: Two Real Roots");
            System.out.println("Root1: " + r1 +" | " + "Root2: " + r2);
        }
        else if(discriminant == 0){
            double r = (-b) / (2*a);
            System.out.println("Nature: Repeated roots");
            System.out.println("Root: " + r);
        }
        else{
            System.out.println("Complex(No Real Roots exist)");
        }
    }
}