import classes.AuthFrame;

import javax.swing.*;

public class MainSwing {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new AuthFrame().setVisible(true));
    }
}

