package bluemart;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class DashboardFrame extends JFrame {

private InventoryPanel inventoryPanel;
private SupplierPanel supplierPanel;
private POSPanel posPanel;
private SettingsPanel settingsPanel;
private JPanel homePanel;
private JPanel contentPanel;

private JButton[] navButtons;

private static final String[] NAV_KEYS = {
"home", "inventory", "pos", "suppliers", "settings"
};

private static final String[] NAV_NAMES = {
"■ Dashboard",
"■ Inventory",
"■ POS / Checkout",
"■ Suppliers",
"■ Settings"
};

private JLabel statProducts;
private JLabel statLowStock;
private JLabel statSuppliers;
private JLabel statCategories;
private JLabel welcomeLabel;

private final Employee currentEmployee;

public DashboardFrame(Employee employee) {
this.currentEmployee = employee;

setTitle("BlueMart Inventory System");
setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

setMinimumSize(new Dimension(1100, 650));
setExtendedState(JFrame.MAXIMIZED_BOTH);
setResizable(true);

buildUI();
showPanel("home");
}

private void buildUI() {
JPanel root = new JPanel(new BorderLayout(0, 0));
root.setBackground(ThemeColors.BG);
setContentPane(root);

root.add(buildHeader(), BorderLayout.NORTH);
root.add(buildSidebar(), BorderLayout.WEST);
root.add(buildContent(), BorderLayout.CENTER);
}

private JPanel buildHeader() {
JPanel header = new JPanel(new BorderLayout());
header.setBackground(ThemeColors.HEADER);
header.setPreferredSize(new Dimension(0, 60));
header.setBorder(BorderFactory.createCompoundBorder(
BorderFactory.createMatteBorder(0, 0, 2, 0, ThemeColors.BUTTON),
BorderFactory.createEmptyBorder(0, 24, 0, 24)
));

JLabel systemLabel = new JLabel("BlueMart — Grocery Inventory System");
systemLabel.setFont(ThemeColors.FONT_H2);
systemLabel.setForeground(ThemeColors.PRIMARY);

String name = "Employee";

if (currentEmployee != null) {
name = currentEmployee.getDisplayName();
}

welcomeLabel = new JLabel("Welcome, " + name + "!");
welcomeLabel.setFont(ThemeColors.FONT_BODY);
welcomeLabel.setForeground(ThemeColors.SUBTEXT);

header.add(systemLabel, BorderLayout.WEST);
header.add(welcomeLabel, BorderLayout.EAST);

return header;
}

private JPanel buildSidebar() {
JPanel sidebar = new JPanel();
sidebar.setLayout(new BoxLayout(sidebar, BoxLayout.Y_AXIS));
sidebar.setBackground(ThemeColors.HEADER);
sidebar.setPreferredSize(new Dimension(230, 0));
sidebar.setBorder(BorderFactory.createMatteBorder(0, 0, 0, 1, ThemeColors.BUTTON));

JPanel logoBlock = new JPanel();
logoBlock.setLayout(new BoxLayout(logoBlock, BoxLayout.Y_AXIS));
logoBlock.setBackground(ThemeColors.HEADER);
logoBlock.setBorder(BorderFactory.createEmptyBorder(22, 18, 22, 18));
logoBlock.setMaximumSize(new Dimension(Integer.MAX_VALUE, 90));

JLabel logoLabel = new JLabel("BlueMart");
logoLabel.setFont(new Font("Arial", Font.BOLD, 26));
logoLabel.setForeground(ThemeColors.PRIMARY);
logoLabel.setAlignmentX(Component.LEFT_ALIGNMENT);

JLabel logoSub = new JLabel("Inventory System");
logoSub.setFont(ThemeColors.FONT_SMALL);
logoSub.setForeground(ThemeColors.MUTED);
logoSub.setAlignmentX(Component.LEFT_ALIGNMENT);

logoBlock.add(logoLabel);
logoBlock.add(Box.createVerticalStrut(3));
logoBlock.add(logoSub);

JSeparator separatorTop = new JSeparator();
separatorTop.setMaximumSize(new Dimension(Integer.MAX_VALUE, 1));
separatorTop.setForeground(ThemeColors.BUTTON);

navButtons = new JButton[NAV_NAMES.length];

for (int i = 0; i < NAV_NAMES.length; i++) {
final String key = NAV_KEYS[i];

JButton button = makeNavButton(NAV_NAMES[i]);

button.addActionListener(new ActionListener() {
@Override
public void actionPerformed(ActionEvent e) {
showPanel(key);
}
});

navButtons[i] = button;
}

JButton logoutButton = makeNavButton("■ Logout");
logoutButton.setForeground(ThemeColors.WARNING);

logoutButton.addActionListener(new ActionListener() {
@Override
public void actionPerformed(ActionEvent e) {
int choice = JOptionPane.showConfirmDialog(
DashboardFrame.this,
"Are you sure you want to log out?",
"Logout",
JOptionPane.YES_NO_OPTION
);

if (choice == JOptionPane.YES_OPTION) {
UserManager.getInstance().logout();

dispose();

LoginFrame loginFrame = new LoginFrame();
loginFrame.setVisible(true);
}
}
});

JSeparator separatorBottom = new JSeparator();
separatorBottom.setMaximumSize(new Dimension(Integer.MAX_VALUE, 1));
separatorBottom.setForeground(ThemeColors.BUTTON);

sidebar.add(logoBlock);
sidebar.add(separatorTop);
sidebar.add(Box.createVerticalStrut(10));

for (JButton button : navButtons) {
sidebar.add(button);
}

sidebar.add(Box.createVerticalGlue());
sidebar.add(separatorBottom);
sidebar.add(logoutButton);
sidebar.add(Box.createVerticalStrut(10));

return sidebar;
}

private JButton makeNavButton(String text) {
final JButton button = new JButton(text);

button.setFont(ThemeColors.FONT_BODY);
button.setForeground(ThemeColors.SUBTEXT);
button.setBackground(ThemeColors.HEADER);
button.setBorder(BorderFactory.createEmptyBorder(13, 22, 13, 22));
button.setHorizontalAlignment(SwingConstants.LEFT);
button.setFocusPainted(false);
button.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
button.setMaximumSize(new Dimension(Integer.MAX_VALUE, 48));
button.setOpaque(true);

button.addMouseListener(new MouseAdapter() {
@Override
public void mouseEntered(MouseEvent e) {
if (!ThemeColors.ACCENT.equals(button.getForeground())) {
button.setBackground(new Color(20, 35, 58));
}
}

@Override
public void mouseExited(MouseEvent e) {
if (!ThemeColors.ACCENT.equals(button.getForeground())) {
button.setBackground(ThemeColors.HEADER);
}
}
});

return button;
}

private JPanel buildContent() {
contentPanel = new JPanel(new CardLayout());
contentPanel.setBackground(ThemeColors.BG);

homePanel = buildHomePanel();
inventoryPanel = new InventoryPanel(this);
posPanel = new POSPanel(this);
supplierPanel = new SupplierPanel(this);
settingsPanel = new SettingsPanel(this);

contentPanel.add(homePanel, "home");
contentPanel.add(inventoryPanel, "inventory");
contentPanel.add(posPanel, "pos");
contentPanel.add(supplierPanel, "suppliers");
contentPanel.add(settingsPanel, "settings");

return contentPanel;
}

private JPanel buildHomePanel() {
JPanel panel = new JPanel(new BorderLayout(0, 0));
panel.setBackground(ThemeColors.BG);
panel.setBorder(BorderFactory.createEmptyBorder(34, 34, 34, 34));

JLabel pageTitle = new JLabel("Dashboard Overview");
pageTitle.setFont(new Font("Arial", Font.BOLD, 26));
pageTitle.setForeground(ThemeColors.TEXT);

JLabel pageSub = new JLabel("Real-time summary of your store inventory");
pageSub.setFont(ThemeColors.FONT_BODY);
pageSub.setForeground(ThemeColors.SUBTEXT);

JPanel titleBlock = new JPanel();
titleBlock.setLayout(new BoxLayout(titleBlock, BoxLayout.Y_AXIS));
titleBlock.setOpaque(false);

pageTitle.setAlignmentX(Component.LEFT_ALIGNMENT);
pageSub.setAlignmentX(Component.LEFT_ALIGNMENT);

titleBlock.add(pageTitle);
titleBlock.add(Box.createVerticalStrut(5));
titleBlock.add(pageSub);

JPanel cardsRow = new JPanel(new GridLayout(1, 4, 18, 0));
cardsRow.setOpaque(false);
cardsRow.setBorder(BorderFactory.createEmptyBorder(28, 0, 0, 0));

statProducts = new JLabel("0");
statLowStock = new JLabel("0");
statSuppliers = new JLabel("0");
statCategories = new JLabel("0");

cardsRow.add(makeStatCard("■ Total Products", statProducts, ThemeColors.PRIMARY));
cardsRow.add(makeStatCard("■ Low Stock", statLowStock, ThemeColors.WARNING));
cardsRow.add(makeStatCard("■ Suppliers", statSuppliers, ThemeColors.ACCENT));
cardsRow.add(makeStatCard("■ Categories", statCategories, ThemeColors.SUCCESS));

JPanel tipPanel = new JPanel(new BorderLayout());
tipPanel.setBackground(ThemeColors.PANEL);
tipPanel.setBorder(BorderFactory.createCompoundBorder(
BorderFactory.createMatteBorder(0, 4, 0, 0, ThemeColors.PRIMARY),
BorderFactory.createEmptyBorder(18, 18, 18, 18)
));

JLabel tipLabel = new JLabel(
"<html>"
+ "<b style='color:#00AEEF'>Tip:</b> "
+ "<span style='color:#A0BED2'>"
+ "Use the Inventory module to add, update, delete, and search products. "
+ "Items with quantity below 10 are treated as low stock."
+ "</span>"
+ "</html>"
);

tipLabel.setFont(ThemeColors.FONT_BODY);
tipPanel.add(tipLabel, BorderLayout.CENTER);

JTextArea descriptionArea = new JTextArea();
descriptionArea.setEditable(false);
descriptionArea.setLineWrap(true);
descriptionArea.setWrapStyleWord(true);
descriptionArea.setBackground(ThemeColors.PANEL);
descriptionArea.setForeground(ThemeColors.TEXT);
descriptionArea.setFont(ThemeColors.FONT_BODY);
descriptionArea.setBorder(BorderFactory.createCompoundBorder(
BorderFactory.createLineBorder(ThemeColors.BUTTON, 1),
BorderFactory.createEmptyBorder(18, 18, 18, 18)
));

descriptionArea.setText(
"BlueMart Inventory System\n\n"
+ "This Java Swing application allows employees to manage product inventory, "
+ "track suppliers, process simple checkout transactions, and view dashboard summaries. "
+ "The system uses Java classes, ArrayList managers, and file handling for simple back-end functionality."
);

JPanel bottomArea = new JPanel(new GridLayout(2, 1, 0, 18));
bottomArea.setOpaque(false);
bottomArea.setBorder(BorderFactory.createEmptyBorder(28, 0, 0, 0));
bottomArea.add(tipPanel);
bottomArea.add(descriptionArea);

panel.add(titleBlock, BorderLayout.NORTH);
panel.add(cardsRow, BorderLayout.CENTER);
panel.add(bottomArea, BorderLayout.SOUTH);

return panel;
}

private JPanel makeStatCard(String label, JLabel numberLabel, Color accent) {
JPanel card = new JPanel();
card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
card.setBackground(ThemeColors.PANEL);
card.setBorder(BorderFactory.createCompoundBorder(
BorderFactory.createMatteBorder(5, 0, 0, 0, accent),
BorderFactory.createEmptyBorder(22, 22, 22, 22)
));

numberLabel.setFont(new Font("Arial", Font.BOLD, 44));
numberLabel.setForeground(accent);
numberLabel.setAlignmentX(Component.LEFT_ALIGNMENT);

JLabel descLabel = new JLabel(label);
descLabel.setFont(ThemeColors.FONT_BODY);
descLabel.setForeground(ThemeColors.SUBTEXT);
descLabel.setAlignmentX(Component.LEFT_ALIGNMENT);

card.add(numberLabel);
card.add(Box.createVerticalStrut(8));
card.add(descLabel);

return card;
}

public void showPanel(String key) {
CardLayout cardLayout = (CardLayout) contentPanel.getLayout();
cardLayout.show(contentPanel, key);

for (int i = 0; i < NAV_KEYS.length; i++) {
boolean active = NAV_KEYS[i].equals(key);

if (active) {
navButtons[i].setForeground(ThemeColors.ACCENT);
navButtons[i].setBackground(new Color(0, 80, 130));
} else {
navButtons[i].setForeground(ThemeColors.SUBTEXT);
navButtons[i].setBackground(ThemeColors.HEADER);
}
}

if ("home".equals(key)) {
refreshDashboard();
}

if ("inventory".equals(key)) {
inventoryPanel.refreshTable(null);
}

if ("pos".equals(key)) {
posPanel.refreshProductList();
}

if ("suppliers".equals(key)) {
supplierPanel.refreshTable(null);
}
}

public void refreshDashboard() {
InventoryManager inventoryManager = InventoryManager.getInstance();
SupplierManager supplierManager = SupplierManager.getInstance();

statProducts.setText(String.valueOf(inventoryManager.getAllProducts().size()));
statLowStock.setText(String.valueOf(inventoryManager.getLowStockProducts().size()));
statSuppliers.setText(String.valueOf(supplierManager.getAllSuppliers().size()));
statCategories.setText(String.valueOf(inventoryManager.getCategoryCount()));
}

public void updateWelcome() {
Employee user = UserManager.getInstance().getCurrentUser();

if (user != null) {
welcomeLabel.setText("Welcome, " + user.getDisplayName() + "!");
}
}
}
