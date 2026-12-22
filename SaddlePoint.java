import java.util.*;
public class SaddlePoint{
    public  static void main(String args[]){
        Scanner scn = new Scanner(System.in);
        int m = scn.nextInt(), n = scn.nextInt();
        int mat[][] = new int[m][n];
        for(int i=0; i<m; i++){
            for(int j=0; j<n; j++){
                mat[i][j] = scn.nextInt();
            }
        }
        for(int i=0; i<m; i++){
            int min = mat[i][0];
            int minCol = 0;
            for(int j=1; j<n; j++){
                if(mat[i][j] < min){
                    min = mat[i][j];
                    minCol = j;
                }
            }
            boolean isColMax = true;
            for(int r=0; r<m; r++){
                if(mat[r][minCol] > min){
                    isColMax = false;
                    break;
                }
            }
            if(isColMax){
                System.out.println("Saddle Point: " + min);
                System.out.print("Row: " + i+1);
                System.out.print(" Col: " + minCol+1);
            }
        }
    }
}