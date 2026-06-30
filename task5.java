package edu.training.jc.oneDimensionalArraysPartTwo;
import java.util.Arrays;

public class task5 {

    public static int[] frequency(int[] arr, int k) {
        int[] f = new int[k + 1];

        for (int i = 0; i < arr.length; i++) {
            int x = arr[i];
            f[x]++;
        }

        return f;
    }

    public static void main(String[] args) {
        int[] a = {3, 1, 2, 3, 1, 5, 2, 3, 4, 1};
        int k = 5;

        System.out.println("Массив A: " + Arrays.toString(a));
        System.out.println("K = " + k);
        System.out.println();

        int[] f = frequency(a, k);

        System.out.println("Частота элементов:");
        for (int i = 1; i <= k; i++) {
            System.out.println("  F[" + i + "] = " + f[i] + "  (число " + i + " встречается " + f[i] + " раз)");
        }
    }
}
