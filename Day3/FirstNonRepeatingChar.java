


import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Scanner;

public class FirstNonRepeatingChar {
 
    public static char firstNonRepeatingChar(String s) {
        if (s == null || s.isEmpty()) return '\0';
        LinkedHashMap<Integer, Integer> count = new LinkedHashMap<>();
        s.codePoints().forEach(cp -> count.put(cp, count.getOrDefault(cp, 0) + 1));
        for (Map.Entry<Integer, Integer> e : count.entrySet()) {
            if (e.getValue() == 1) {
                return (char) e.getKey().intValue();
            }
        }
        return '\0';
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String input = sc.nextLine();
        char ans = firstNonRepeatingChar(input);
        if (ans == '\0') {
            System.out.println("No non-repeating character found.");
        } else {
            System.out.println("First non-repeating character: " + ans);
        }
        sc.close();
    }
}

    

