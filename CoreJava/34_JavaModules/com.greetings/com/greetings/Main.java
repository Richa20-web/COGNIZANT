package com.greetings;

import com.utils.StringUtils;

public class Main {
    public static void main(String[] args) {
        String msg = "hello modules!";
        String capitalized = StringUtils.capitalize(msg);
        System.out.println("Original Message: " + msg);
        System.out.println("Capitalized via Module utility: " + capitalized);
    }
}
