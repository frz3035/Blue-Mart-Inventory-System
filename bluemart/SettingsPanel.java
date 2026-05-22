package bluemart;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class SettingsPanel extends JPanel {

private JTextField displayNameField;
private JPasswordField oldPasswordField;
private JPasswordField newPasswordField;
private JPasswordField confirmPasswordField;

private final DashboardFrame dashboard;
private final UserManager userManager = UserManager.getInstance();

public SettingsPanel(DashboardFrame dashboard) {
this.dashboard = dashboard;

setLayout(new BorderLayout());
setBackground(ThemeColors.BG);
setBorder(BorderFactory.createEmptyBorder(30, 30, 30, 30));

buildUI();
}

private void buildUI() {
JLabel title = new JLabel("Settings");
title.setFont(new Font("Arial", Font.BOLD, 22));
title.setForeground(ThemeColors.TEXT);
title.setBorder(BorderFactory.createEmptyBorder(0, 0, 18, 0));

JPanel mainPanel = new JPanel(new BorderLayout(20, 0));
mainPanel.setOpaque(false);

JPanel accountPanel = buildAccountPanel();
JPanel aboutPanel = buildAboutPanel();

mainPanel.add(accountPanel, BorderLayout.WEST);
mainPanel.add(aboutPanel, BorderLayout.CENTER);

add(title, BorderLayout.NORTH);
add(mainPanel, BorderLayout.CENTER);
}

private JPanel buildAccountPanel() {
JPanel panel = new JPanel();
panel.setBackground(ThemeColors.PANEL);
panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
panel.setPreferredSize(new Dimension(390, 0));
panel.setBorder(BorderFactory.createCompoundBorder(
BorderFactory.createLineBorder(ThemeColors.BUTTON, 1),
BorderFactory.createEmptyBorder(20, 20, 20, 20)
));

JLabel accountTitle = new JLabel("Employee Account");
accountTitle.setFont(ThemeColors.FONT_H1);
accountTitle.setForeground(ThemeColors.PRIMARY);
accountTitle.setAlignmentX(Component.LEFT_ALIGNMENT);

displayNameField = makeField();

oldPasswordField = new JPasswordField();
newPasswordField = new JPasswordField();
confirmPasswordField = new JPasswordField();

stylePasswordField(oldPasswordField);
stylePasswordField(newPasswordField);
stylePasswordField(confirmPasswordField);

Employee currentUser = userManager.getCurrentUser();

if (currentUser != null) {
displayNameField.setText(currentUser.getDisplayName());
}

JButton saveNameButton = makeButton("Save Display Name", ThemeColors.BUTTON);
JButton changePasswordButton = makeButton("Change Password", ThemeColors.SUCCESS);

saveNameButton.addActionListener(new ActionListener() {
@Override
public void actionPerformed(ActionEvent e) {
saveDisplayName();
}
});

changePasswordButton.addActionListener(new ActionListener() {
@Override
public void actionPerformed(ActionEvent e) {
changePassword();
}
});

panel.add(accountTitle);
panel.add(Box.createVerticalStrut(18));

panel.add(makeLabel("Display Name"));
panel.add(Box.createVerticalStrut(5));
panel.add(displayNameField);
panel.add(Box.createVerticalStrut(12));
panel.add(saveNameButton);

panel.add(Box.createVerticalStrut(28));

panel.add(makeLabel("Old Password"));
panel.add(Box.createVerticalStrut(5));
panel.add(oldPasswordField);

panel.add(Box.createVerticalStrut(12));

panel.add(makeLabel("New Password"));
panel.add(Box.createVerticalStrut(5));
panel.add(newPasswordField);

panel.add(Box.createVerticalStrut(12));

panel.add(makeLabel("Confirm New Password"));
panel.add(Box.createVerticalStrut(5));
panel.add(confirmPasswordField);

panel.add(Box.createVerticalStrut(16));
panel.add(changePasswordButton);

return panel;
}

private JPanel buildAboutPanel() {
JPanel panel = new JPanel(new BorderLayout());
panel.setBackground(ThemeColors.PANEL);
panel.setBorder(BorderFactory.createCompoundBorder(
BorderFactory.createLineBorder(ThemeColors.BUTTON, 1),
BorderFactory.createEmptyBorder(20, 20, 20, 20)
));

JLabel aboutTitle = new JLabel("About System");
aboutTitle.setFont(ThemeColors.FONT_H1);
aboutTitle.setForeground(ThemeColors.PRIMARY);
aboutTitle.setBorder(BorderFactory.createEmptyBorder(0, 0, 14, 0));

JTextArea aboutText = new JTextArea();
aboutText.setEditable(false);
aboutText.setBackground(ThemeColors.FIELD_BG);
aboutText.setForeground(ThemeColors.TEXT);
aboutText.setFont(ThemeColors.FONT_BODY);
aboutText.setLineWrap(true);
aboutText.setWrapStyleWord(true);
aboutText.setBorder(BorderFactory.createEmptyBorder(16, 16, 16, 16));

aboutText.setText(
"System Name: BlueMart Inventory System\n\n"
+ "Purpose:\n"
+ "This system helps grocery store employees manage products, suppliers, and checkout transactions.\n\n"
+ "Main Features:\n"
+ "- Employee login and signup\n"
+ "- Dashboard overview\n"
+ "- Inventory CRUD\n"
+ "- Supplier CRUD\n"
+ "- POS / Checkout\n"
+ "- Basic employee settings\n\n"
+ "Technology Used:\n"
+ "- Java Swing\n"
+ "- NetBeans IDE\n"
+ "- JDK 8\n"
+ "- ArrayList and file handling for simple back-end functionality"
);

panel.add(aboutTitle, BorderLayout.NORTH);
panel.add(new JScrollPane(aboutText), BorderLayout.CENTER);

return panel;
}

private void saveDisplayName() {
String displayName = displayNameField.getText().trim();

if (displayName.isEmpty()) {
JOptionPane.showMessageDialog(this,
"Display name cannot be empty.",
"Validation Error",
JOptionPane.WARNING_MESSAGE);
return;
}

userManager.updateDisplayName(displayName);
dashboard.updateWelcome();

JOptionPane.showMessageDialog(this,
"Display name updated successfully.",
"Success",
JOptionPane.INFORMATION_MESSAGE);
}

private void changePassword() {
String oldPassword = new String(oldPasswordField.getPassword());
String newPassword = new String(newPasswordField.getPassword());
String confirmPassword = new String(confirmPasswordField.getPassword());

if (oldPassword.isEmpty() || newPassword.isEmpty() || confirmPassword.isEmpty()) {
JOptionPane.showMessageDialog(this,
"Please fill in all password fields.",
"Validation Error",
JOptionPane.WARNING_MESSAGE);
return;
}

if (newPassword.length() < 6) {
JOptionPane.showMessageDialog(this,
"New password must be at least 6 characters.",
"Validation Error",
JOptionPane.WARNING_MESSAGE);
return;
}

if (!newPassword.equals(confirmPassword)) {
JOptionPane.showMessageDialog(this,
"New password and confirm password do not match.",
"Validation Error",
JOptionPane.WARNING_MESSAGE);
confirmPasswordField.setText("");
return;
}

boolean success = userManager.changePassword(oldPassword, newPassword);

if (success) {
JOptionPane.showMessageDialog(this,
"Password changed successfully.",
"Success",
JOptionPane.INFORMATION_MESSAGE);

oldPasswordField.setText("");
newPasswordField.setText("");
confirmPasswordField.setText("");
} else {
JOptionPane.showMessageDialog(this,
"Old password is incorrect.",
"Password Error",
JOptionPane.ERROR_MESSAGE);

oldPasswordField.setText("");
oldPasswordField.requestFocus();
}
}

private JLabel makeLabel(String text) {
JLabel label = new JLabel(text);
label.setFont(ThemeColors.FONT_SMALL);
label.setForeground(ThemeColors.SUBTEXT);
label.setAlignmentX(Component.LEFT_ALIGNMENT);
return label;
}

private JTextField makeField() {
JTextField field = new JTextField();
field.setFont(ThemeColors.FONT_BODY);
field.setBackground(ThemeColors.FIELD_BG);
field.setForeground(ThemeColors.TEXT);
field.setCaretColor(ThemeColors.PRIMARY);
field.setBorder(BorderFactory.createCompoundBorder(
BorderFactory.createLineBorder(ThemeColors.BUTTON, 1),
BorderFactory.createEmptyBorder(8, 10, 8, 10)
));
field.setMaximumSize(new Dimension(Integer.MAX_VALUE, 36));
field.setAlignmentX(Component.LEFT_ALIGNMENT);
return field;
}

private void stylePasswordField(JPasswordField field) {
field.setFont(ThemeColors.FONT_BODY);
field.setBackground(ThemeColors.FIELD_BG);
field.setForeground(ThemeColors.TEXT);
field.setCaretColor(ThemeColors.PRIMARY);
field.setBorder(BorderFactory.createCompoundBorder(
BorderFactory.createLineBorder(ThemeColors.BUTTON, 1),
BorderFactory.createEmptyBorder(8, 10, 8, 10)
));
field.setMaximumSize(new Dimension(Integer.MAX_VALUE, 36));
field.setAlignmentX(Component.LEFT_ALIGNMENT);
}

private JButton makeButton(String text, Color bg) {
JButton button = new JButton(text);
button.setFont(ThemeColors.FONT_BODY);
button.setBackground(bg);
button.setForeground(ThemeColors.TEXT);
button.setBorder(BorderFactory.createEmptyBorder(9, 12, 9, 12));
button.setFocusPainted(false);
button.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
button.setOpaque(true);
button.setMaximumSize(new Dimension(Integer.MAX_VALUE, 38));
button.setAlignmentX(Component.LEFT_ALIGNMENT);
return button;
}
}
