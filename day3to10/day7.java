package day3to10;

import java.util.Scanner;

// While loop

public class day7 {

    static public void main() {
        // A loop repeats a block of code multiple times. Instead of writing the same
        // code over and over, you use loops!

        // How it works:

        // Check condition
        // If true, execute code
        // Go back to step 1
        // If false, exit loop

        // while (condition) {

        // // Code to repeat
        // // Don't forget to update the condition

        // }

        int count = 1;

        while (count < 5) {
            System.out.println("count" + count);
            count++;

        }

        int b = 10;
        do {
            System.out.println("Prints once!"); // Executes once!
        } while (b < 5);

        // Sentinel Loop (Stop on special value)

        Scanner scanner = new Scanner(System.in);

        int num = 0;
        while (num != -1) {
            System.out.print("Enter number (-1 to stop): ");
            num = scanner.nextInt();
        }

        scanner.close();

    }

}
