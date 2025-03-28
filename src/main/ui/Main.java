package ui;

import java.io.FileNotFoundException;

import model.EventLog;

public class Main {
    public static void main(String[] args) throws Exception {
        try {
            EventLog.getInstance();
            // new StockApp();
            new StockGui();
        } catch (FileNotFoundException e) {
            System.out.println("Unable to run application: file not found");
        }
    }
}
