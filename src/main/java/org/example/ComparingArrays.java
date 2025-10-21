package org.example;

import java.util.Scanner;

public class ComparingArrays {
    public static void main(String[] args) {
//        int[] numbers1 = {12, 15, 16, 87, 24};
//        int[] numbers2 = {12, 15, 16, 87, 25};
//        boolean isEqual = isEqual(numbers1, numbers2);
//        System.out.println("Are arrays equal? " + isEqual);

        int[] numbers1 = new int[5];
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter numbers: ");
        for (int i = 0; i < numbers1.length; i++) numbers1[i] = scanner.nextInt();
        int[] numbers2 = new int[5];
        Scanner scanner2 = new Scanner(System.in);
        System.out.println("Enter numbers: ");
        for (int i = 0; i < numbers2.length; i++) numbers2[i] = scanner2.nextInt();
        boolean isEqual = isEqual(numbers1, numbers2);
        System.out.println("Are arrays equal? " + isEqual);
    }

    public static boolean isEqual(int[] numbers1, int[] numbers2) {
        if (numbers1.length != numbers2.length) return false;
        for (int i = 0; i < numbers1.length; i++) {
            if (numbers1[i] != numbers2[i]) return false;
        }
        return true;
    }

}

