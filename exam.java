import java.util.Scanner;

public class exam {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of sections (X): ");
        int X = sc.nextInt();

        System.out.print("Enter number of students per section (Y): ");
        int Y = sc.nextInt();

        System.out.print("Enter number of students who passed (Z): ");
        int Z = sc.nextInt();

        int totalStudents = X * Y;

        if (Z > totalStudents / 2) {
            System.out.println("YES, more than 50% students passed.");
        } else {
            System.out.println("NO, 50% or fewer students passed.");
        }

        sc.close();
    }
}
