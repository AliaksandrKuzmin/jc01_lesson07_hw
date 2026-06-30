package edu.training.jc.oneDimensionalArraysPartTwo;
import java.util.Arrays;

public class task6 {
     static void main() {
        int[] A = {4, 2, 7, 2, 4, 9, 7, 1, 4};
        int[] B = getUniqueElements(A);

        System.out.println("Исходный массив: " + Arrays.toString(A));
        System.out.println("Массив без повторов: " + Arrays.toString(B));
    }

    public static int[] getUniqueElements(int[] A) {
        int n = A.length;
        int[] temp = new int[n];
        int count = 0;

        for (int i = 0; i < n; i++) {
            boolean isDuplicate = false;

            for (int j = 0; j < count; j++) {
                if (temp[j] == A[i]) {
                    isDuplicate = true;
                    break;
                }
            }

            if (!isDuplicate) {
                temp[count] = A[i];
                count++;
            }
        }

        int[] B = new int[count];
        for (int i = 0; i < count; i++) {
            B[i] = temp[i];
        }
        return B;
    }
}
