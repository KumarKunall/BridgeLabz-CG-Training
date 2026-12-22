import java.util.*;
public class MatrixRotation{
    public static void main(String args[]){
        Scanner scn = new Scanner(System.in);
        System.out.println("Enter the value of row");
        int m = scn.nextInt();
        System.out.println("Enter the value of Column");
        int n = scn.nextInt();
        int mat[][] = new int[m][n]; 
        int num = 1;
        for(int i=0; i<m; i++){
            for(int j=0; j<n; j++){
                mat[i][j] = num;
                num++;
            }
        }
        for(int i=0; i<n; i++){
            for(int j=i+1; j<n; j++){
                int t = mat[i][j];
                mat[i][j] = mat[j][i];
                mat[j][i] = t;
            }
        }
        for(int i=0; i<n; i++){
            int l = 0, r = n-1;
            while(l < r){
                int t = mat[i][l];
                mat[i][l] = mat[i][r];
                mat[i][r] = t;
                l++;
                r--;
            }
        }
        for(int i=0; i<m; i++){
            for(int j=0; j<n; j++){
                System.out.print(mat[i][j]+"  ");
            }
            System.out.println();
        }
    }
}
