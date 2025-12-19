import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the coordinates: ");

        double X = sc.nextDouble();
        double Y = sc.nextDouble();

        if (X + Y == 0) {
            System.out.print("Origin");
        } else
            if (X > 0 && Y > 0) {
            System.out.print("Q1");
        } else
            if (X < 0 && Y > 0) {
            System.out.print("Q2");
        } else
            if (X < 0 && Y < 0) {
                System.out.print("Q3");
            } else {
                System.out.print("Q4");
            }


        sc.close();
    }
}