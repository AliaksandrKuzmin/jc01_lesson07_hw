package edu.training.jc.oneDimensionalArraysPartTwo;
import java.util.Arrays;

public class task2 {

    public static boolean isPalindrome(char[] a) {
        int left = 0;
        int right = a.length - 1;

        while (left < right) {
            if (a[left] != a[right]) {
                return false;
            }
            left++;
            right--;
        }
        return true;
    }

    public static void main(String[] args) {
        char[] a1 = {'a', 'a', 'd', 'a', 'a'};
        char[] a2 = {'y', 'e', 'l', 'y', 'o'};

        System.out.println(Arrays.toString(a1) + " → " + (isPalindrome(a1) ? "палиндром" : "не палиндром"));
        System.out.println(Arrays.toString(a2) + " → " + (isPalindrome(a2) ? "палиндром" : "не палиндром"));
    }
}
