package com.epam.training.guillermina_ritta;

public class MaximumOfArray {
    public static int findMax(int[] arr) {
        int max = arr[0];
        for (int num : arr) {
            if (num > max) {
                max = num;
            }
        }
        return max;
    }
    public static void main(String [] args) {
        int[] array = {3, 4, 5, 8};
        System.out.println("Maximum value in the array is: " + MaximumOfArray.findMax(array));
    }
}
