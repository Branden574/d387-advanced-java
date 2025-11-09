package edu.wgu.d387_sample_code;

import java.util.Locale;
import java.util.ResourceBundle;

public class WelcomeMessageThreads {

    public static void main(String[] args) {
        Thread englishThread = new Thread(() -> {
            ResourceBundle bundle = ResourceBundle.getBundle("messages", Locale.ENGLISH);
            System.out.println(bundle.getString("welcome.message"));
        });

        Thread frenchThread = new Thread(() -> {
            ResourceBundle bundle = ResourceBundle.getBundle("messages", Locale.FRENCH);
            System.out.println(bundle.getString("welcome.message"));
        });

        englishThread.start();
        frenchThread.start();

        try {
            englishThread.join();
            frenchThread.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}
