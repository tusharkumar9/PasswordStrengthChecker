package com.security.password;

import java.io.*;

public class ReportWriter {
    private String filename;

    public ReportWriter(String filename) {
        this.filename = filename;
    }

    public void writeReport(String password, String strength) {
        try (FileWriter fw = new FileWriter(filename, true);
             BufferedWriter bw = new BufferedWriter(fw);
             PrintWriter out = new PrintWriter(bw)) {

            out.println("Password: " + password + " | Strength: " + strength);

        } catch (IOException e) {
            System.out.println("Error writing to file: " + e.getMessage());
        }
    }
}
