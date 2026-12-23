import java.util.*;
public class PascalTriangle{
    public static void main(String[] args) {
        Scanner scn = new Scanner(System.in);
        System.out.println("Enter the value of N (number of lines");
        int n = scn.nextInt();
        for(int i=0; i<n; i++){
            int num = 1;
            for(int j=0; j<=i; j++){
                System.out.print(num+" ");
                num = num * (i-j)/(j+1);
            }
            System.out.println();
        }
    }
}
