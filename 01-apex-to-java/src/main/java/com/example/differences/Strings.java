package com.example.differences;

public class Strings {

    public static boolean equalsOperator(String s1, String s2) {
        return s1 == s2;
    }

    public static boolean equalsMethod(String s1, String s2) {
        return s1.equals(s2);
    }

    public static boolean equalsMethodIgnoreCase(String s1, String s2) {
        return s1.equalsIgnoreCase(s2);
    }

    public static void main(String[] args) {
        String a = "abc";
        String b = new String("abc");


        System.out.println(" ==: " + equalsOperator(a, b));
        System.out.println(" equals(): " + equalsMethod(a, b));

//        a and b hold the same text but are two different objects. == asks "is this the same object?", while .equals()
//        asks "is the text the same?". In Apex == would have said true, so this is the habit to break.

        String c = "abc";
        System.out.println(" == no new: " + equalsOperator(a, c));

//        The above is why it is important to remember that comparisons can slip through the cracks Apex compares
//        differently than Java

        String d = "ABC";
        System.out.println(" equalsIgnoreCase(): " + equalsMethodIgnoreCase(a, d));
    }
}
