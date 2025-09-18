import java.util.Scanner;

public class average_strict {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter A: ");
        int A = sc.nextInt();
        System.out.print("Enter B: ");
        int B = sc.nextInt();
        System.out.print("Enter C: ");
        int C = sc.nextInt();

        double avg = (A + B) / 2.0;

        if (avg > C) {
            System.out.println("YES, average (" + avg + ") is strictly greater than " + C);
        } else {
            System.out.println("NO, average (" + avg + ") is not strictly greater than " + C);
        }

        sc.close();
    }
}
