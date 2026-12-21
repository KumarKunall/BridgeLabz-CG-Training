import java.util.*;
public class AccessChecker{
    public static void main(String[] args) {
        Scanner scn = new Scanner(System.in);
        System.out.println("Enter the value of code");
        int code = scn.nextInt();
        System.out.print("Code " + code + " -> ");
        System.out.print("View: "+ ((code & 1) != 0 ? "Yes" : "No" )+ " | ");
        System.out.print("Edit: " + ((code & 2) != 0 ? "Yes" : "No" )+ " | ");
        System.out.print("Delete: " + ((code & 4) != 0 ? "Yes" : "No"));
    }
}