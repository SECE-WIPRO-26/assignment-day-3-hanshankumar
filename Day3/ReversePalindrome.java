
import java.util.Scanner;
public class ReversePalindrome {




    public static String reverse(String s) {
        StringBuilder sb = new StringBuilder(s);
        return sb.reverse().toString();
    }

    public static boolean isPalindrome(String s) {
        String cleaned = s.replaceAll("\\s+", "").toLowerCase();
        return cleaned.equals(reverse(cleaned));
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String input = sc.nextLine();
        String rev = reverse(input);
        System.out.println("Reversed: " + rev);
        System.out.println("Is palindrome? " + (isPalindrome(input) ? "Yes" : "No"));
        sc.close();
    }
}

    

