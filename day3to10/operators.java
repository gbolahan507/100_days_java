package day3to10;

public class operators {
    public static void main(String[] args) {

        // CASE 1 POST (i++) = Use, THEN increment

        int i = 7;
        // int j = i++;
        i++;

        // Answer: j = 7, i = 8

        System.out.println(i);
        // System.out.println(j);

        // CASE 2 Increment, THEN use
        int x = 10;
        // int y = ++x;
        ++x;

        System.out.println(x);

        // System.out.println(y);

        // Tenary operator

        String z = (i > 20) ? "true" : "false";

        System.out.println(z);

        // Challenge 1: Basic Calculator

        // Create variables for two numbers and perform all operations

        int a = 10;
        int b = 5;

        int sum = a + b;
        int minus = a - b;
        int multiply = a * b;
        double divide = a / b;
        double modulus = a % b;

        System.out.println(sum);
        System.out.println(minus);
        System.out.println(multiply);
        System.out.println(divide);
        System.out.println(modulus);

        // Challenge 2: Even or Odd Checker

        String isEvenOrOdd = (a % 2 == 0) ? "Even" : "False";

        System.out.println(isEvenOrOdd);

        // /

        // Challenge 5: Voting Eligibility
        // Check if person can vote (age >= 18 AND is citizen)

        int age = 20;
        boolean isCitizen = true;
        boolean canVote = (age >= 18) && isCitizen;
        System.out.println("Can vote? " + canVote);

    }
}
