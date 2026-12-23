import java.util.*;
public class SequenceFinder {
    public static void main(String args[]){
        Scanner scn = new Scanner(System.in);
        System.out.println("Enter the value of n (no. of elements)");
        int n = scn.nextInt();
        int arr[] = new int[n];
        System.out.println("Enter the values");
        for(int i=0; i<n; i++) arr[i] = scn.nextInt();
        Arrays.sort(arr);
        int count = 1;
        int max = 1;
        for(int i = 1; i < arr.length; i++) {
            if(arr[i] == arr[i-1]) continue;
            if(arr[i] == arr[i-1] + 1) count++;
            max = Math.max(max, count);
        }
        System.out.println(count);
    }
}
