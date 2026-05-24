package com.dsa.utils;

import java.util.Arrays;

/**
 * Utility helpers for array problems.
 */
public class ArrayUtils {

    /** Print a 1D array nicely */
    public static void print(int[] arr) {
        System.out.println(Arrays.toString(arr));
    }

    /** Print a 2D array (matrix) nicely */
    public static void print(int[][] matrix) {
        for (int[] row : matrix) System.out.println(Arrays.toString(row));
    }

    /** Swap two elements in an array */
    public static void swap(int[] arr, int i, int j) {
        int tmp = arr[i]; arr[i] = arr[j]; arr[j] = tmp;
    }

    /** Deep copy a 2D array */
    public static int[][] deepCopy(int[][] matrix) {
        return Arrays.stream(matrix).map(int[]::clone).toArray(int[][]::new);
    }
}
