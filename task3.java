package edu.training.jc.oneDimensionalArraysPartTwo;
import java.util.Arrays;

public class task3 {

    public static int[] merge(int[] a, int[] b) {
        int[] c = new int[a.length + b.length];
        int i = 0, j = 0, k = 0;

        while (i < a.length && j < b.length) {
            if (a[i] <= b[j]) {
                c[k++] = a[i++];
            } else {
                c[k++] = b[j++];
            }
        }

        while (i < a.length) c[k++] = a[i++];
        while (j < b.length) c[k++] = b[j++];

        return c;
    }

    public static void main(String[] args) {
        int[] a = {1, 3, 5, 7, 9};
        int[] b = {2, 4, 6, 8, 10, 12};

        System.out.println("Массив A: " + Arrays.toString(a));
        System.out.println("Массив B: " + Arrays.toString(b));

        int[] c = merge(a, b);

        System.out.println("Массив C: " + Arrays.toString(c));
    }
}
