import java.util.*;
public class MaxSubarray {
    public static void main(String[] args) {
        Scanner scn = new Scanner(System.in);
        System.out.println("Enter the value of N (no. of elements)");
        int n = scn.nextInt();
        int arr[] = new int[n];
        for(int i=0; i<n; i++) arr[i] = scn.nextInt();
        int max1 = arr[0], max2 = arr[0];
        for(int i=0; i<n; i++){
            max1 = Math.max(max1, arr[i]+max1);
            max2 = Math.max(max2, max1);
        }
        System.out.println(max2);
    }
}
