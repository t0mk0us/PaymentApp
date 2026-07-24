package com.tam.credit.card.pmnt.util;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class CvvValidator {

    private static final String CVV_REGEX = "^[0-9]{3,4}$"; // 3 or 4 digits

    public static boolean isValidCvv(String cvv) {
        if (cvv == null || cvv.trim().isEmpty()) {
            return false;
        }
        Pattern pattern = Pattern.compile(CVV_REGEX);
        Matcher matcher = pattern.matcher(cvv);
        return matcher.matches();
    }

    public static void main(String[] args) {
        System.out.println("Valid CVV '123': " + isValidCvv("123"));
        System.out.println("Valid CVV '1234': " + isValidCvv("1234"));
        System.out.println("Invalid CVV '12': " + isValidCvv("12"));
        System.out.println("Invalid CVV '12345': " + isValidCvv("12345"));
        System.out.println("Invalid CVV 'abc': " + isValidCvv("abc"));
    }
}
