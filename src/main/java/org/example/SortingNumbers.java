package org.example;

import java.util.Arrays;
import java.util.Scanner;

public class SortingNumbers {
    public static void main(String[] args) {
        /*int[] nums = {51, 48, 96, 25, 33};
        Arrays.sort(nums);
        System.out.println(Arrays.toString(nums));*/

        int[] numbers = new int[10];
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter numbers: ");
        for (int i = 0; i < numbers.length; i++) {
            numbers[i] = scanner.nextInt();
        }
        Arrays.sort(numbers);
        System.out.println(Arrays.toString(numbers));
    }
}