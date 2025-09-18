import java.util.Scanner;

public class hour {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter daily work hours (X): ");
        int X = sc.nextInt();

        System.out.print("Enter Chill Day hours (Y): ");
        int Y = sc.nextInt();

        int totalHours = (4 * X) + Y;

        System.out.println("Total working hours in one week: " + totalHours);

        sc.close();
    }
}
