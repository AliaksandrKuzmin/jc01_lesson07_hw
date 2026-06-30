package edu.training.jc.oneDimensionalArraysPartTwo;
import java.util.Arrays;

public class task4 {
    public static int secondMax(int[] arr) {
        int max       = Integer.MIN_VALUE;
        int secondMax = Integer.MIN_VALUE;

        for (int element : arr) {
            if (element > max) {
                secondMax = max;
                max = element;
            } else if (element > secondMax && element != max) {
                secondMax = element;
            }
        }

        return secondMax;
    }

    public static void main(String[] args) {
        int[] arr1 = {3, 1, 4, 1, 5, 9, 2, 6};
        int[] arr2 = {-5, -1, -3, -2};

        printArray(arr1, secondMax(arr1));
        printArray(arr2, secondMax(arr2));
    }

    public static void printArray(int[] arr, int secondMax) {
        System.out.println(Arrays.toString(arr) + " -> secondMax: " + secondMax);
    }
}
