import java.util.Scanner;

public class average {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter A: ");
        int A = sc.nextInt();
        System.out.print("Enter C: ");
        int C = sc.nextInt();
        if ((A + C) % 2 == 0) {
            int B = (A + C) / 2;
            System.out.println("YES, B exists: " + B);
        } else {
            System.out.println("NO, integer B does not exist.");
        }
    }
}
