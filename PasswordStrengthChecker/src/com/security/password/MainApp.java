package com.security.password;

import java.util.Scanner;

public class MainApp {
    // ANSI escape codes for colors & bold
    public static final String RESET  = "\u001B[0m";
    public static final String BOLD   = "\u001B[1m";
    public static final String RED    = "\u001B[31m";
    public static final String GREEN  = "\u001B[32m";
    public static final String YELLOW = "\u001B[33m";

    // helper for padding/centering
    public static String centerLine(String text, int width) {
        int padding = (width - text.length()) / 2;
        if (padding < 0) padding = 0;
        return " ".repeat(padding) + text;
    }

    // 777 ASCII banner
    public static void print777Banner(int termWidth) {
        String[] banner = {
            "  _____   _____   _____ ",
            " |___  | |___  | |___  |",
            "    / /     / /     / / ",
            "   / /     / /     / /  ",
            "  / /     / /     / /   ",
            " /_/     /_/     /_/    "
        };

        for (String line : banner) {
            System.out.println(BOLD + YELLOW + centerLine(line, termWidth) + RESET);
        }

        System.out.println();
        System.out.println(BOLD + GREEN + centerLine("  P A S S W O R D  S T R E N G T H  C H E C K E R ", termWidth) + RESET);
        System.out.println(BOLD + RED + centerLine("===============================================================", termWidth) + "\n" + RESET);
        System.out.println(BOLD + GREEN + centerLine("  M a d e  B y  T U S H A R  -  The CEO", termWidth) + RESET);
        System.out.println(BOLD + RED + centerLine("===============================================================", termWidth) + "\n" + RESET);
    }

    public static void main(String[] args) {
        int termWidth = 140; // wider centering for better middle alignment

        // 🎉 777 intro banner
        print777Banner(termWidth);

        // 🔑 Password Strength Logic
        Scanner sc = new Scanner(System.in);
        StrengthChecker checker = new RuleBasedChecker(); // your implementation
        ReportWriter writer = new ReportWriter("password_report.txt");

        while (true) {
            System.out.print("Enter your password (or type 'exit' to quit): ");
            String userInput = sc.nextLine();

            if (userInput.equalsIgnoreCase("exit")) {
                System.out.println();
                System.out.println(
                    BOLD + GREEN +
                    centerLine("Thank you for using " + YELLOW + "777" + RESET + BOLD + GREEN + "!", termWidth)
                );
                System.out.println(BOLD + RED + centerLine("===============================================================", termWidth) + "\n" + RESET);
                break;
            }

            Password p = new Password(userInput);
            String strength = checker.checkStrength(p.getValue());

            // 🎯 Colorful Output
            if (strength.equals("Weak")) {
                System.out.println(RED + BOLD + "Password Strength: " + strength + RESET);
            } else if (strength.equals("Medium")) {
                System.out.println(YELLOW + BOLD + "Password Strength: " + strength + RESET);
            } else {
                System.out.println(GREEN + BOLD + "Password Strength: " + strength + RESET);
            }

            writer.writeReport(p.getValue(), strength);
            System.out.println("Result saved to password_report.txt\n");
        }

        sc.close();
    }
}
