import java.util.*;
public class ChangeFinder {
    public static void main(String[] args) {
        Scanner scn = new Scanner(System.in);
        System.out.println("Enter the value of Paid money");
        int paid = scn.nextInt();
        System.out.println("Enter the value of Fare");
        int fare = scn.nextInt();
        int change = paid - fare;
        int notes[] = {500, 200, 100, 50, 20, 10, 5, 2, 1};
        System.out.print("Change Owed: Rs " + change + " ");
        for (int i = 0; i < notes.length; i++) {
            int count = change / notes[i];
            if (count > 0) {
                System.out.print(notes[i] + "x" + count + " | ");
            }
            change = change % notes[i];
        }
    }
}
