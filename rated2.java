import java.util.Scanner;

public class rated2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of children (N): ");
        int N = sc.nextInt();

        System.out.print("Enter number of candies you already have (X): ");
        int X = sc.nextInt();

        int remaining = Math.max(0, N - X);

        int packets = (remaining + 3) / 4;

        System.out.println("Minimum packets to buy: " + packets);

        sc.close();
    }
}
