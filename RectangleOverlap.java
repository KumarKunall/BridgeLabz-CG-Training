import java.util.*;
public class RectangleOverlap{
    public static void main(String[] args) {
        Scanner scn = new Scanner(System.in);
        System.out.println("Enter x1, x2, x3, x4");
        int x1 = scn.nextInt(), x2 = scn.nextInt(), x3 = scn.nextInt(), x4 = scn.nextInt();
        System.out.println("Enter y1, y2, y3, y4");
        int y1 = scn.nextInt(), y2 = scn.nextInt(), y3 = scn.nextInt(), y4 = scn.nextInt();
        int width = Math.min(x2, x4) - Math.max(x1, x3);
        int height = Math.min(y2, y4) - Math.max(y1, y3);
        int area = width * height;
        if(width > 0 && height > 0){
            System.out.println("Zones Overlap: Yes" +" | "+ "OverLap Area: "+ area + " sq.m");
        }else{
            System.out.println("Zones Overlap: No " +" | " + "Overlap Area: 0" + " sq.m");
        }
    }
}