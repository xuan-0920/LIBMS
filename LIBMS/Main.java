package LIBMS;

import LIBMS.dataStructures.LinkedListStorage;
import LIBMS.ui.MainPage;

import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            // Create an instance of LinkedListStorage
            LinkedListStorage storage = new LinkedListStorage();

            // Create and display the main page of the application
            new MainPage(storage).setVisible(true);
        });
    }
}
