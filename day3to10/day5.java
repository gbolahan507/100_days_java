package day3to10;

import java.util.Scanner;

// Conditional statement

public class day5 {

    static public void main(String args[]) {

        int age = 20;

        if (age >= 18) {
            System.out.println("You can vote!");
        }

        // check if even or odd

        int number = 7;

        if (number % 2 == 0) {
            System.out.println("Even");
        } else {
            System.out.println("Odd");
        }

        // Nested if statement

        boolean hasLicense = true;

        if (age >= 18) {
            if (hasLicense) {
                System.out.println("You can drive!");
            } else {
                System.out.println("Get a license first");
            }
        } else {
            System.out.println("Too young to drive");
        }

        boolean hasTicket = true;

        if (age >= 18 && hasTicket) {
            System.out.println("You can enter the concert");
        }

        String password = "java123";
        // String userInput = "java123";

        Scanner scanner = new Scanner(System.in);

        String userInput = scanner.next();

        if (userInput.equals(password)) {
            System.out.print("Login successful");
        } else {
            System.out.println("Wrong password");
        }

        scanner.close();

    }
}
