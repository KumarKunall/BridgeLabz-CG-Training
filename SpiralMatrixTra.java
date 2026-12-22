import java.util.*;
public class SpiralMatrixTra{
    public static void main(String args[]){
        Scanner scn = new Scanner(System.in);
        System.out.println("Enter the  value of row");
        int m = scn.nextInt();
        System.out.println("Enter the value  of column");
        int n = scn.nextInt();
        int mat[][] = new int[m][n];
        int num = 1;
        for(int i=0; i<m; i++){
            for(int j=0; j<n; j++){
                mat[i][j] = num;
                num++;
            }
        }
        int top = 0, bottom = m-1, left = 0, right = n-1;
        while(top <= bottom && left <= right){
            for(int i=left; i<=right; i++){
                System.out.print(mat[top][i]+" ");
            }
            top++;
            for(int i=top; i<=bottom; i++){
                System.out.print(mat[i][right]+" ");
            }
            right--;
            if(top <= bottom){
                for(int i=right; i>=left; i--){
                    System.out.print(mat[bottom][i]+" ");
                }
                bottom--;
            }
            if(left <= right){
                for(int i=bottom; i>=top; i--){
                    System.out.print(mat[i][left]+" ");
                }
                left++;
            }
        }
    }
}