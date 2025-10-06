package mms;

import java.util.Scanner;

public class MMSMain {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.println("Choose interface: 1. GUI 2. Text-Based");
            int choice = Integer.parseInt(scanner.nextLine());
            if (choice == 1) {
                javax.swing.SwingUtilities.invokeLater(() -> new MMSGUI().setVisible(true));
            } else {
                new MMSTBI().run();
            }
        } catch (NumberFormatException e) {
            System.out.println("Invalid input. Please enter 1 for GUI or 2 for Text-Based interface.");
        }
    }
}
