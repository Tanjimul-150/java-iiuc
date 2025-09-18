import java.util.Scanner;

public class string2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a word: ");
        String word = scanner.nextLine();

        if (!word.isEmpty()) {
            String capitalized = word.substring(0, 1).toUpperCase() + word.substring(1);
            System.out.println("Capitalized: " + capitalized);
        } else {
            System.out.println("Empty input!");
        }
    }
}
