import java.util.Scanner;

public class assignment {
     public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter start time (X in PM): ");
        int X = sc.nextInt();

        if (X + 3 <= 10) {
            System.out.println("Yes, he can complete all assignments on time.");
        } else {
            System.out.println("No, he cannot complete all assignments on time.");
        }
    }
}
