package com.security.password;

import java.util.*;

public class RuleBasedChecker extends StrengthChecker {

    private static final Set<String> commonPasswords = new HashSet<>(
        Arrays.asList("123456", "password", "qwerty", "admin", "letmein")
    );

    @Override
    public String checkStrength(String password) {
        int score = 0;

        if (password.length() >= 8) score++;
        if (password.matches(".*[A-Z].*")) score++;
        if (password.matches(".*[a-z].*")) score++;
        if (password.matches(".*\\d.*")) score++;
        if (password.matches(".*[@#$%^&+=!].*")) score++;
        if (!commonPasswords.contains(password.toLowerCase())) score++;

        if (score <= 2) return "Weak";
        else if (score <= 4) return "Medium";
        else return "Strong";
    }
}
