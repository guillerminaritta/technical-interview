package com.epam.training.guillermina_ritta;

public class StringBuilderUsage {
    public static void main(String[] args) {
        StringBuilder sb = new StringBuilder("HELLO");
        sb.append(" WORLD"); // "HELLO WORLD"
        sb.insert(5, ","); // "HELLO, WORLD"
        sb.delete(5, 6); // "HELLO WORLD"
        sb.reverse(); // "DLROW OLLEH"
        sb.reverse(); // "HELLO WORLD"
        String result = sb.toString();
        System.out.println(result);
    }
}
