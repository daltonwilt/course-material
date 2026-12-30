package com.example.differences;

public class Numbers {

    public static void main(String[] args) {
        // Integer is an object, so it can be null (like Apex). A primitive int cannot.
        Integer x = null;
        System.out.println("x is null: " + (x == null));

        // Autoboxing calls Integer.valueOf(), which reuses cached objects for -128 to 127.
        // c and d point to the same object, so == is true.
        Integer c = 100, d = 100;
        System.out.println("100 ==: " + (c == d));

        // 1000 is outside the cache, so e and f are two separate objects.
        // == compares references; equals() compares values. Always use equals() for objects.
        Integer e = 1000, f = 1000;
        System.out.println("1000 ==: " + (e == f));
        System.out.println("1000 equals(): " + e.equals(f));

        // Unboxing: Java calls x.intValue() to get an int. x is null, so this throws
        // NullPointerException. It compiles fine and only fails at runtime.
        int y = x;
        System.out.println(y);
    }
}
