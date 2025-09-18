import java.util.Scanner;

public class water {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter status of Bottle 1 (0 or 1): ");
        int B1 = sc.nextInt();

        System.out.print("Enter status of Bottle 2 (0 or 1): ");
        int B2 = sc.nextInt();

        System.out.print("Enter status of Bottle 3 (0 or 1): ");
        int B3 = sc.nextInt();

        int emptyCount = 0;
        if (B1 == 0)
            emptyCount++;
        if (B2 == 0)
            emptyCount++;
        if (B3 == 0)
            emptyCount++;

        if (emptyCount >= 2) {
            System.out.println("Water filling time");
        } else {
            System.out.println("Not now");
        }

        sc.close();
    }
}
