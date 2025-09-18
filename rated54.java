import java.util.Scanner;

public class rated54 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter profit of Company A (P): ");
        int P = sc.nextInt();

        System.out.print("Enter profit of Company B (Q): ");
        int Q = sc.nextInt();

        System.out.print("Enter profit of Company C (R): ");
        int R = sc.nextInt();

        System.out.print("Enter profit of Company D (S): ");
        int S = sc.nextInt();

        boolean monopoly = P > (Q + R + S) ||
                Q > (P + R + S) ||
                R > (P + Q + S) ||
                S > (P + Q + R);

        if (monopoly) {
            System.out.println("Yes, there is a monopoly in the market.");
        } else {
            System.out.println("No, there is no monopoly.");
        }
    }
}
