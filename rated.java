import java.util.Scanner;

public class rated {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter amount of pulp (N kg): ");
        int N = sc.nextInt();

        int totalPages = N * 1000;

        int notebooks = totalPages / 100;

        System.out.println("Total notebooks that can be made: " + notebooks);

        sc.close();
    }
}
