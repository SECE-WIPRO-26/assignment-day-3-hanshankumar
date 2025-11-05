
import java.util.Scanner;
public class Arraystats {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("How many elements? ");
        int n = sc.nextInt();
        if (n <= 0) {
            System.out.println("No elements.");
            sc.close();
            return;
        }

        int[] arr = new int[n];
        System.out.println("Enter " + n + " integers:");
        for (int i = 0; i < n; i++) arr[i] = sc.nextInt();

        long sum = 0;
        int max = arr[0], min = arr[0];
        for (int v : arr) {
            sum += v;
            if (v > max) max = v;
            if (v < min) min = v;
        }
        double average = (double) sum / n;

        System.out.println("Sum: " + sum);
        System.out.printf("Average: %.2f%n", average);
        System.out.println("Max: " + max);
        System.out.println("Min: " + min);
        sc.close();
    }
}

    

