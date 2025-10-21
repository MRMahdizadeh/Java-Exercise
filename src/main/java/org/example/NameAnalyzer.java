package org.example;

public class NameAnalyzer {
    public static void main(String[] args) {
        String[] names = {"seyyedAli", "Mohammad", "seyyedHassan", "Fatemeh"};
        int count = countSeyyeds(names);
        System.out.println("تعداد سیدها: " + count);
    }


    public static int countSeyyeds(String[] names) {
        int count = 0;
        for (String name : names) {
            if (name.toLowerCase().startsWith("seyyed")) count++;
        }
        return count;
    }
}
