package day3to10;

import java.util.Scanner;

public class day4 {

    static public void main() {

        String message = "This is java programming";
        String emptystring = "";
        int age = 12;

        // String concatination;

        String firstName = "Hameed";
        String lastName = "Habeeblahi";

        String fullName = firstName + "" + lastName;

        System.out.println(fullName);
        System.out.println(message);
        System.out.println(message);
        System.out.println(emptystring);

        // printf() - Formatted output

        // Format specifiers:

        // %s - String
        // %d - Integer
        // %f - Float/Double
        // %.2f - Float with 2 decimal places
        // %n - New line

        System.out.printf("my name is %s name", firstName);
        System.out.printf("my age is %d years old ", age);

        // Taking input from the user

        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter first name");

        String thirdName = scanner.next();

        System.out.println("Enter Middle name");

        String middleName = scanner.next();

        System.out.println("My thirdname is" + thirdName + "" + "and my middle name is" + middleName);

        scanner.close();

    }
}
