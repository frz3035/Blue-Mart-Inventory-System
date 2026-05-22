package bluemart;

import javax.swing.SwingUtilities;
import javax.swing.UIManager;

public class Main {

public static void main(String[] args) {

SwingUtilities.invokeLater(new Runnable() {
@Override
public void run() {
try {

UIManager.setLookAndFeel(UIManager.getCrossPlatformLookAndFeelClassName());
} catch (Exception e) {

System.err.println("Could not set Look and Feel: " + e.getMessage());
}

new LoginFrame().setVisible(true);
}
});
}
}
