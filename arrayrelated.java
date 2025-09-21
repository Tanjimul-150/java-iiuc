import java.util.Arrays;
import java.util.Scanner;

public class arrayrelated {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // 6. Search for an element in an array
        int[] arr = { 5, 12, 7, 19, 3, 8 };
        System.out.print("Enter number to search: ");
        int search = sc.nextInt();
        boolean found = false;
        for (int num : arr) {
            if (num == search) {
                found = true;
                break;
            }
        }
        if (found)
            System.out.println(search + " found in array.");
        else
            System.out.println(search + " not found in array.");

        // 7. Sort an array (Ascending Order)
        Arrays.sort(arr);
        System.out.println("Sorted array: " + Arrays.toString(arr));

        sc.nextLine(); 

        // 8. Check if a string is palindrome
        System.out.print("Enter a string: ");
        String str = sc.nextLine();
        String rev = new StringBuilder(str).reverse().toString();
        if (str.equalsIgnoreCase(rev))
            System.out.println(str + " is a Palindrome.");
        else
            System.out.println(str + " is not a Palindrome.");

        // 9. Count vowels and consonants in a string
        System.out.print("Enter another string: ");
        String input = sc.nextLine().toLowerCase();
        int vowels = 0, consonants = 0;
        for (char ch : input.toCharArray()) {
            if (Character.isLetter(ch)) {
                if ("aeiou".indexOf(ch) != -1)
                    vowels++;
                else
                    consonants++;
            }
        }
        System.out.println("Vowels: " + vowels);
        System.out.println("Consonants: " + consonants);

        // 10. Convert string to uppercase and lowercase
        System.out.print("Enter a string to convert: ");
        String text = sc.nextLine();
        System.out.println("Uppercase: " + text.toUpperCase());
        System.out.println("Lowercase: " + text.toLowerCase());

    }
}
