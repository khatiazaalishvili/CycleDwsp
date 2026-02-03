package org.example;
import java.util.Arrays;

public class CycleSwap {

    public static void cycleSwap(int[] array) {
        if (array == null || array.length <= 1) return;

        int last = array[array.length - 1];
        for (int i = array.length - 1; i > 0; i--) {
            array[i] = array[i - 1];
        }
        array[0] = last;
    }

    public static void cycleSwap(int[] array, int shift) {
        if (array == null || array.length <= 1 || shift == 0) return;

        int n = array.length;
        shift = shift % n;

        int[] temp = Arrays.copyOf(array, n);
        for (int i = 0; i < n; i++) {
            array[(i + shift) % n] = temp[i];
        }
    }
}