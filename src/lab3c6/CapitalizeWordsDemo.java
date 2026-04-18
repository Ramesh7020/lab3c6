package lab3c6;
import java.util.Scanner;

public class CapitalizeWordsDemo {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a sentence: ");
        String input = sc.nextLine();

        String result = capitalizeWords(input);

        System.out.println("Capitalized string: " + result);

        sc.close();
    }

    // User-defined function
    public static String capitalizeWords(String str) {
        String[] words = str.trim().split("\\s+");
        String result = "";

        for (String word : words) {
            if (word.length() > 0) {
                result += Character.toUpperCase(word.charAt(0)) +
                          word.substring(1).toLowerCase() + " ";
            }
        }

        return result.trim();
    }
}