package edu.training.jc.oneDimensionalArraysPartTwo;
import java.util.Arrays;

public class task1 {
    public static void cyclicShift(int[] a, int k) {
            int n = a.length;
            k = k % n;

            int[] temp = new int[n];
            for (int i = 0; i < n; i++) {
                temp[(i + k) % n] = a[i];
            }

            for (int i = 0; i < n; i++) {
                a[i] = temp[i];
            }
        }

        public static void main(String[] args) {
        int[] a = {1, 2, 3, 4, 5, 6, 7};
        int k = 3;

        System.out.println("Исходный массив: " + Arrays.toString(a));
        System.out.println("Сдвиг вправо на K = " + k);

        cyclicShift(a, k);
        System.out.println("Результат:       " + Arrays.toString(a));
    }
}
