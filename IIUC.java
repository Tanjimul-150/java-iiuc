import java.util.Scanner;

public class IIUC {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of friends (N): ");
        long N = sc.nextLong();
        System.out.print("Enter cost per subscription (X): ");
        long X = sc.nextLong();

        long subscriptions = (N + 5) / 6;

        long totalCost = subscriptions * X;

        System.out.println("Minimum subscriptions required: " + subscriptions);
        System.out.println("Minimum total cost: " + totalCost + " Taka");
    }
}
