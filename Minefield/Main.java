package Minefield;


import javax.swing.*;
import java.awt.*;

public class Main {
    public static void main(String[] args) {

        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (ClassNotFoundException e) {
            throw new RuntimeException(e);
        } catch (InstantiationException e) {
            throw new RuntimeException(e);
        } catch (IllegalAccessException e) {
            throw new RuntimeException(e);
        } catch (UnsupportedLookAndFeelException e) {
            throw new RuntimeException(e);
        }

        SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                Minefield minefield = new Minefield();
                minefield.setSize(800, 800);
                minefield.setLayout(new GridLayout(16,16));
                minefield.setVisible(true);
                minefield.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
                minefield.setResizable(false);
            }
        });
    }
}