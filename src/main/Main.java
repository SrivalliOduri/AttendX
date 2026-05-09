package main;

import com.formdev.flatlaf.FlatDarkLaf;
import ui.LoginFrame;

public class Main {

    public static void main(String[] args) {

        FlatDarkLaf.setup();

        LoginFrame frame = new LoginFrame();
        frame.setVisible(true);
    }
}