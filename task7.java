package edu.training.jc.oneDimensionalArraysPartTwo;
import java.util.Arrays;
public class task7 {

    public static void reverse(int[] a, int l, int r) {
        while (l < r) {
            int temp = a[l];
            a[l] = a[r];
            a[r] = temp;
            l++;
            r--;
        }
    }

    public static void main(String[] args) {
        int[] a = {1, 2, 3, 4, 5, 6, 7};
        int l = 2, r = 5;

        System.out.println("Исходный массив: " + Arrays.toString(a));
        System.out.println("L = " + l + ", R = " + r);

        reverse(a, l, r);

        System.out.println("Результат: " + Arrays.toString(a));
    }
}
