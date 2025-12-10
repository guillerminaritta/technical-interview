package com.epam.training.guillermina_ritta;

public class SumNonPrime {
    public static boolean isPrime(int n) {
        if (n <= 1) return false; // 0 and 1 are not prime numbers
        for (int i = 2; i <= Math.sqrt(n); i++) {
            if (n % i == 0) return false;
        }
        return true;
    }

    public static int sumNonPrimes(int [] arr) {
        int sum = 0;
        for (int num : arr) {
            if (!isPrime(num)) {
                sum += num;
            }
        }
        return sum;
    }

    public static void main(String [] args) {
        int[] array = {3, 4, 5, 8, 10, 13};
        System.out.println("Sum of non-prime numbers in the array is: " + SumNonPrime.sumNonPrimes(array));
    }
}
