
import java.util.Scanner;

public class string1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter number of words: ");
        int n = scanner.nextInt();
        scanner.nextLine();

        for (int i = 0; i < n; i++) {
            System.out.print("Enter word #" + (i + 1) + ": ");
            String word = scanner.nextLine();

            if (word.length() > 10) {
                String abbreviation = word.charAt(0) + String.valueOf(word.length() - 2)
                        + word.charAt(word.length() - 1);
                System.out.println("Abbreviated: " + abbreviation);
            } else {
                System.out.println("Unchanged: " + word);
            }
        }

        scanner.close();
    }
}
