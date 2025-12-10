package com.epam.training.guillermina_ritta;

public class Palindrome {
    public static boolean isPalindrome(String s) {
        String reserved = new StringBuilder(s).reverse().toString();
        return s.equals(reserved);
    }
    public static void main(String[] args) {
        System.out.println(Palindrome.isPalindrome("level"));
    }
}
