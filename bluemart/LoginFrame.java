package bluemart;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class LoginFrame extends JFrame {

private JTextField usernameField;
private JPasswordField passwordField;

public LoginFrame() {
setTitle("BlueMart – Employee Login");
setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

setMinimumSize(new Dimension(900, 650));
setExtendedState(JFrame.MAXIMIZED_BOTH);
setResizable(true);

buildUI();
}

private void buildUI() {
JPanel root = new JPanel(new BorderLayout());
root.setBackground(ThemeColors.BG);
setContentPane(root);

JPanel wrapper = new JPanel(new GridBagLayout());
wrapper.setBackground(ThemeColors.BG);

JPanel card = new JPanel(new GridBagLayout());
card.setBackground(ThemeColors.PANEL);
card.setPreferredSize(new Dimension(460, 560));
card.setBorder(BorderFactory.createEmptyBorder(45, 60, 45, 60));

GridBagConstraints gbc = new GridBagConstraints();
gbc.gridx = 0;
gbc.weightx = 1.0;
gbc.fill = GridBagConstraints.HORIZONTAL;
gbc.insets = new Insets(0, 0, 0, 0);

int row = 0;

JLabel logoLabel = new JLabel("BlueMart", JLabel.CENTER);
logoLabel.setFont(new Font("Arial", Font.BOLD, 38));
logoLabel.setForeground(ThemeColors.PRIMARY);
gbc.gridy = row++;
gbc.insets = new Insets(0, 0, 4, 0);
card.add(logoLabel, gbc);

JLabel subtitleLabel = new JLabel("Grocery Inventory System", JLabel.CENTER);
subtitleLabel.setFont(ThemeColors.FONT_BODY);
subtitleLabel.setForeground(ThemeColors.SUBTEXT);
gbc.gridy = row++;
gbc.insets = new Insets(0, 0, 20, 0);
card.add(subtitleLabel, gbc);

JSeparator separator = new JSeparator();
separator.setForeground(ThemeColors.PRIMARY);
gbc.gridy = row++;
gbc.insets = new Insets(0, 0, 20, 0);
card.add(separator, gbc);

JLabel loginTitle = new JLabel("Employee Login", JLabel.CENTER);
loginTitle.setFont(new Font("Arial", Font.BOLD, 20));
loginTitle.setForeground(ThemeColors.TEXT);
gbc.gridy = row++;
gbc.insets = new Insets(0, 0, 28, 0);
card.add(loginTitle, gbc);

JLabel usernameLabel = makeFieldLabel("Username");
gbc.gridy = row++;
gbc.insets = new Insets(0, 0, 6, 0);
card.add(usernameLabel, gbc);

usernameField = makeTextField();
gbc.gridy = row++;
gbc.insets = new Insets(0, 0, 16, 0);
card.add(usernameField, gbc);

JLabel passwordLabel = makeFieldLabel("Password");
gbc.gridy = row++;
gbc.insets = new Insets(0, 0, 6, 0);
card.add(passwordLabel, gbc);

passwordField = new JPasswordField();
styleTextField(passwordField);
gbc.gridy = row++;
gbc.insets = new Insets(0, 0, 28, 0);
card.add(passwordField, gbc);

JButton loginButton = makePrimaryButton("LOGIN");
gbc.gridy = row++;
gbc.insets = new Insets(0, 0, 16, 0);
card.add(loginButton, gbc);

JLabel signupLink = new JLabel("No account yet? Create one here", JLabel.CENTER);
signupLink.setFont(ThemeColors.FONT_SMALL);
signupLink.setForeground(ThemeColors.ACCENT);
signupLink.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
gbc.gridy = row++;
gbc.insets = new Insets(0, 0, 0, 0);
card.add(signupLink, gbc);

loginButton.addActionListener(new ActionListener() {
@Override
public void actionPerformed(ActionEvent e) {
doLogin();
}
});

passwordField.addKeyListener(new KeyAdapter() {
@Override
public void keyPressed(KeyEvent e) {
if (e.getKeyCode() == KeyEvent.VK_ENTER) {
doLogin();
}
}
});

signupLink.addMouseListener(new MouseAdapter() {
@Override
public void mouseClicked(MouseEvent e) {
new SignupFrame(LoginFrame.this).setVisible(true);
}

@Override
public void mouseEntered(MouseEvent e) {
signupLink.setForeground(ThemeColors.PRIMARY);
}

@Override
public void mouseExited(MouseEvent e) {
signupLink.setForeground(ThemeColors.ACCENT);
}
});

wrapper.add(card);
root.add(wrapper, BorderLayout.CENTER);

JLabel footer = new JLabel("BlueMart © 2025 | School Final Project", JLabel.CENTER);
footer.setFont(ThemeColors.FONT_SMALL);
footer.setForeground(ThemeColors.MUTED);
footer.setBorder(BorderFactory.createEmptyBorder(0, 0, 14, 0));
root.add(footer, BorderLayout.SOUTH);
}

private void doLogin() {
String username = usernameField.getText().trim();
String password = new String(passwordField.getPassword());

if (username.isEmpty() || password.isEmpty()) {
JOptionPane.showMessageDialog(this,
"Please enter your username and password.",
"Login Error",
JOptionPane.WARNING_MESSAGE);
return;
}

Employee employee = UserManager.getInstance().login(username, password);

if (employee != null) {
dispose();
new DashboardFrame(employee).setVisible(true);
} else {
JOptionPane.showMessageDialog(this,
"Incorrect username or password.\nPlease try again.",
"Login Failed",
JOptionPane.ERROR_MESSAGE);
passwordField.setText("");
passwordField.requestFocus();
}
}

private JLabel makeFieldLabel(String text) {
JLabel label = new JLabel(text);
label.setFont(ThemeColors.FONT_SMALL);
label.setForeground(ThemeColors.SUBTEXT);
return label;
}

private JTextField makeTextField() {
JTextField field = new JTextField();
styleTextField(field);
return field;
}

private void styleTextField(JTextField field) {
field.setFont(ThemeColors.FONT_BODY);
field.setBackground(ThemeColors.FIELD_BG);
field.setForeground(ThemeColors.TEXT);
field.setCaretColor(ThemeColors.PRIMARY);
field.setBorder(BorderFactory.createCompoundBorder(
BorderFactory.createLineBorder(ThemeColors.PRIMARY, 1),
BorderFactory.createEmptyBorder(10, 12, 10, 12)
));
field.setPreferredSize(new Dimension(320, 44));
}

public static JButton makePrimaryButton(String text) {
JButton button = new JButton(text);
button.setFont(ThemeColors.FONT_H2);
button.setBackground(ThemeColors.BUTTON);
button.setForeground(ThemeColors.TEXT);
button.setBorder(BorderFactory.createEmptyBorder(12, 30, 12, 30));
button.setFocusPainted(false);
button.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
button.setOpaque(true);
button.setPreferredSize(new Dimension(320, 46));

button.addMouseListener(new MouseAdapter() {
@Override
public void mouseEntered(MouseEvent e) {
button.setBackground(ThemeColors.BUTTON_HOV);
}

@Override
public void mouseExited(MouseEvent e) {
button.setBackground(ThemeColors.BUTTON);
}
});

return button;
}
}
