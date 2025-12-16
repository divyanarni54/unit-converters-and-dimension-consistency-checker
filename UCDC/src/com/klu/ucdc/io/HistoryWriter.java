package com.klu.ucdc.io;

import java.io.FileWriter;

public class HistoryWriter {

    public static void save(String text) {
        try {
            FileWriter fw = new FileWriter("history.txt", true);
            fw.write(text + "\n");
            fw.close();
        } catch (Exception e) {
            System.out.println("Error saving history!");
        }
    }
}
