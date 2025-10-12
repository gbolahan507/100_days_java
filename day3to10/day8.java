package day3to10;

//  Break, Continue & Loop Control - Complete Guide

public class day8 {

    static public void main(String[] args) {

        for (int i = 5; i < 10; i++) {
            System.out.println(i);
        }

        // Break
        System.out.println("Break");

        for (int i = 1; i <= 10; i++) {
            if (i == 5) {
                break;
            }

            System.out.println(i);
        }

        // use case 2

        for (int i = 1; i <= 5; i++) {
            if (i == 3)
                break;
            System.out.print(i + " ");
        }

        // CONTINUE

        System.out.println("Continue");

        for (int i = 1; i <= 10; i++) {
            if (i == 5) {
                continue;
            }
            System.out.println(i);
        }

        // use case 2
        for (int i = 1; i <= 5; i++) {
            if (i == 3)
                continue;
            System.out.print(i + " ");
        }

        // Enhance for loop i.e for each loop

        int[] ages = { 5, 4, 9, 24, 92 };
        int target = 9;

        for (int age : ages) {
            if (age == target) {
                System.out.println("Age found");

            }
        }

    }

}
