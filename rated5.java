import java.util.Scanner;

public class rated5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Alice's minimum temperature (A): ");
        int A = sc.nextInt();

        System.out.print("Enter Bob's maximum temperature (B): ");
        int B = sc.nextInt();

        System.out.print("Enter Charlie's minimum temperature (C): ");
        int C = sc.nextInt();

        int requiredMin = Math.max(A, C);

        if (requiredMin <= B) {
            System.out.println("Yes");
        } else {
            System.out.println("No");
        }

    }
}
