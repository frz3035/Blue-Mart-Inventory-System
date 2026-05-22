package bluemart;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class SignupFrame extends JFrame {

private JTextField displayNameField;
private JTextField usernameField;
private JPasswordField passwordField;
private JPasswordField confirmField;

private final JFrame parent;

public SignupFrame(JFrame parent) {
this.parent = parent;
setTitle("BlueMart – Create Account");
setSize(460, 580);
setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
setLocationRelativeTo(parent);
setResizable(false);
buildUI();
}

private void buildUI() {
JPanel root = new JPanel(new BorderLayout());
root.setBackground(ThemeColors.BG);
setContentPane(root);

JPanel card = new JPanel();
card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
card.setBackground(ThemeColors.PANEL);
card.setBorder(BorderFactory.createEmptyBorder(40, 50, 40, 50));

JLabel title = new JLabel("Create Account");
title.setFont(ThemeColors.FONT_TITLE);
title.setForeground(ThemeColors.PRIMARY);
title.setAlignmentX(Component.CENTER_ALIGNMENT);

JLabel subtitle = new JLabel("Fill in your employee details");
subtitle.setFont(ThemeColors.FONT_SMALL);
subtitle.setForeground(ThemeColors.SUBTEXT);
subtitle.setAlignmentX(Component.CENTER_ALIGNMENT);

displayNameField = makeField();
usernameField = makeField();
passwordField = new JPasswordField();
confirmField = new JPasswordField();
styleField(passwordField);
styleField(confirmField);

JButton registerBtn = LoginFrame.makePrimaryButton(" CREATE ACCOUNT ");
registerBtn.setAlignmentX(Component.CENTER_ALIGNMENT);
registerBtn.addActionListener(new ActionListener() {
@Override public void actionPerformed(ActionEvent e) { doRegister(); }
});

JLabel backLink = new JLabel("Already have an account? Log In");
backLink.setFont(ThemeColors.FONT_SMALL);
backLink.setForeground(ThemeColors.ACCENT);
backLink.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
backLink.setAlignmentX(Component.CENTER_ALIGNMENT);
backLink.addMouseListener(new MouseAdapter() {
@Override public void mouseClicked(MouseEvent e) { dispose(); }
@Override public void mouseEntered(MouseEvent e) { backLink.setForeground(ThemeColors.PRIMARY); }
@Override public void mouseExited(MouseEvent e) { backLink.setForeground(ThemeColors.ACCENT); }
});

card.add(title);
card.add(Box.createVerticalStrut(6));
card.add(subtitle);
card.add(Box.createVerticalStrut(28));

card.add(fieldLabel("Display Name (your full name)"));
card.add(Box.createVerticalStrut(5));
card.add(displayNameField);
card.add(Box.createVerticalStrut(14));

card.add(fieldLabel("Username"));
card.add(Box.createVerticalStrut(5));
card.add(usernameField);
card.add(Box.createVerticalStrut(14));

card.add(fieldLabel("Password"));
card.add(Box.createVerticalStrut(5));
card.add(passwordField);
card.add(Box.createVerticalStrut(14));

card.add(fieldLabel("Confirm Password"));
card.add(Box.createVerticalStrut(5));
card.add(confirmField);
card.add(Box.createVerticalStrut(28));

card.add(registerBtn);
card.add(Box.createVerticalStrut(14));
card.add(backLink);

JPanel wrapper = new JPanel(new GridBagLayout());
wrapper.setBackground(ThemeColors.BG);
wrapper.add(card);
root.add(wrapper, BorderLayout.CENTER);
}

private void doRegister() {
String displayName = displayNameField.getText().trim();
String username = usernameField.getText().trim();
String password = new String(passwordField.getPassword());
String confirm = new String(confirmField.getPassword());

if (displayName.isEmpty() || username.isEmpty() || password.isEmpty()) {
JOptionPane.showMessageDialog(this,
"Please fill in all fields.", "Validation Error",
JOptionPane.WARNING_MESSAGE);
return;
}
if (username.length() < 4) {
JOptionPane.showMessageDialog(this,
"Username must be at least 4 characters.", "Validation Error",
JOptionPane.WARNING_MESSAGE);
return;
}
if (password.length() < 6) {
JOptionPane.showMessageDialog(this,
"Password must be at least 6 characters.", "Validation Error",
JOptionPane.WARNING_MESSAGE);
return;
}
if (!password.equals(confirm)) {
JOptionPane.showMessageDialog(this,
"Passwords do not match.", "Validation Error",
JOptionPane.WARNING_MESSAGE);
confirmField.setText("");
return;
}

boolean ok = UserManager.getInstance().register(username, password, displayName);
if (ok) {
JOptionPane.showMessageDialog(this,
"Account created successfully!\nYou can now log in.",
"Success", JOptionPane.INFORMATION_MESSAGE);
dispose();
} else {
JOptionPane.showMessageDialog(this,
"Username \"" + username + "\" is already taken.\nPlease choose another.",
"Registration Failed", JOptionPane.ERROR_MESSAGE);
}
}

private JTextField makeField() {
JTextField tf = new JTextField();
styleField(tf);
return tf;
}

private void styleField(JTextField tf) {
tf.setFont(ThemeColors.FONT_BODY);
tf.setBackground(ThemeColors.FIELD_BG);
tf.setForeground(ThemeColors.TEXT);
tf.setCaretColor(ThemeColors.PRIMARY);
tf.setBorder(BorderFactory.createCompoundBorder(
BorderFactory.createLineBorder(ThemeColors.BUTTON, 1),
BorderFactory.createEmptyBorder(10, 12, 10, 12)));
tf.setMaximumSize(new Dimension(Integer.MAX_VALUE, 46));
tf.setAlignmentX(Component.LEFT_ALIGNMENT);
}

private JLabel fieldLabel(String text) {
JLabel lbl = new JLabel(text);
lbl.setFont(ThemeColors.FONT_SMALL);
lbl.setForeground(ThemeColors.SUBTEXT);
lbl.setAlignmentX(Component.LEFT_ALIGNMENT);
return lbl;
}
}
