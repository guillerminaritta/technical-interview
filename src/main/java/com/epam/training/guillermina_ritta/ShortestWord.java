package com.epam.training.guillermina_ritta;

import java.sql.SQLOutput;

public class ShortestWord {
    public static String shortestWord(String[] words) {
        String shortest = words[0];
        for (String word : words) {
            if (word.length() < shortest.length()) {
                shortest = word;
            }
        }
        return shortest;
    }

    public static void main(String args[]) {
        String[] words = {"HI", "HELLO", "JAVA", "CODE"};
        System.out.println("The shortest word is: " + shortestWord(words));
    }
}
