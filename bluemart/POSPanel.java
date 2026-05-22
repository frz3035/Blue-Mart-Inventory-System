package bluemart;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

public class POSPanel extends JPanel {

private JComboBox<Product> productCombo;
private JTextField quantityField;
private JTextField paymentField;

private JLabel totalLabel;
private JLabel changeLabel;

private JTable cartTable;
private DefaultTableModel cartModel;

private JTextArea receiptArea;

private double totalAmount = 0.0;

private final DashboardFrame dashboard;
private final InventoryManager inventoryManager = InventoryManager.getInstance();

public POSPanel(DashboardFrame dashboard) {
this.dashboard = dashboard;

setLayout(new BorderLayout(12, 12));
setBackground(ThemeColors.BG);
setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

buildUI();
refreshProductList();
}

private void buildUI() {
JLabel title = new JLabel("POS / Checkout");
title.setFont(new Font("Arial", Font.BOLD, 22));
title.setForeground(ThemeColors.TEXT);
title.setBorder(BorderFactory.createEmptyBorder(0, 0, 16, 0));

add(title, BorderLayout.NORTH);

JPanel leftPanel = buildCheckoutPanel();
JPanel centerPanel = buildCartPanel();

add(leftPanel, BorderLayout.WEST);
add(centerPanel, BorderLayout.CENTER);
}

private JPanel buildCheckoutPanel() {
JPanel panel = new JPanel();
panel.setBackground(ThemeColors.PANEL);
panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
panel.setPreferredSize(new Dimension(320, 0));
panel.setBorder(BorderFactory.createCompoundBorder(
BorderFactory.createLineBorder(ThemeColors.BUTTON, 1),
BorderFactory.createEmptyBorder(18, 16, 18, 16)
));

JLabel panelTitle = new JLabel("Checkout Details");
panelTitle.setFont(ThemeColors.FONT_H1);
panelTitle.setForeground(ThemeColors.PRIMARY);
panelTitle.setAlignmentX(Component.LEFT_ALIGNMENT);

productCombo = new JComboBox<Product>();
productCombo.setMaximumSize(new Dimension(Integer.MAX_VALUE, 36));
productCombo.setFont(ThemeColors.FONT_BODY);
productCombo.setBackground(ThemeColors.FIELD_BG);
productCombo.setForeground(ThemeColors.TEXT);
productCombo.setAlignmentX(Component.LEFT_ALIGNMENT);

quantityField = makeField();
paymentField = makeField();

JButton addToCartBtn = makeButton("Add to Cart", ThemeColors.SUCCESS);
JButton checkoutBtn = makeButton("Checkout", ThemeColors.BUTTON);
JButton clearBtn = makeButton("Clear Cart", ThemeColors.DANGER);

totalLabel = makeBigLabel("Total: PHP 0.00");
changeLabel = makeBigLabel("Change: PHP 0.00");

addToCartBtn.addActionListener(new ActionListener() {
@Override
public void actionPerformed(ActionEvent e) {
addToCart();
}
});

checkoutBtn.addActionListener(new ActionListener() {
@Override
public void actionPerformed(ActionEvent e) {
checkout();
}
});

clearBtn.addActionListener(new ActionListener() {
@Override
public void actionPerformed(ActionEvent e) {
clearCart();
}
});

panel.add(panelTitle);
panel.add(Box.createVerticalStrut(18));

panel.add(makeLabel("Select Product"));
panel.add(Box.createVerticalStrut(5));
panel.add(productCombo);

panel.add(Box.createVerticalStrut(14));
panel.add(makeLabel("Quantity"));
panel.add(Box.createVerticalStrut(5));
panel.add(quantityField);

panel.add(Box.createVerticalStrut(14));
panel.add(addToCartBtn);

panel.add(Box.createVerticalStrut(24));
panel.add(totalLabel);

panel.add(Box.createVerticalStrut(14));
panel.add(makeLabel("Payment Amount"));
panel.add(Box.createVerticalStrut(5));
panel.add(paymentField);

panel.add(Box.createVerticalStrut(14));
panel.add(checkoutBtn);

panel.add(Box.createVerticalStrut(8));
panel.add(clearBtn);

panel.add(Box.createVerticalStrut(20));
panel.add(changeLabel);

return panel;
}

private JPanel buildCartPanel() {
JPanel panel = new JPanel(new BorderLayout(0, 12));
panel.setOpaque(false);

cartModel = new DefaultTableModel(new String[]{
"Product ID", "Name", "Qty", "Price", "Subtotal"
}, 0) {
@Override
public boolean isCellEditable(int row, int column) {
return false;
}
};

cartTable = new JTable(cartModel);
cartTable.setFont(ThemeColors.FONT_BODY);
cartTable.setRowHeight(30);
cartTable.setBackground(ThemeColors.PANEL);
cartTable.setForeground(ThemeColors.TEXT);
cartTable.setSelectionBackground(ThemeColors.TABLE_SEL);
cartTable.setSelectionForeground(ThemeColors.TEXT);
cartTable.setGridColor(new Color(28, 50, 80));

cartTable.getTableHeader().setBackground(ThemeColors.TABLE_HDR);
cartTable.getTableHeader().setForeground(ThemeColors.TEXT);
cartTable.getTableHeader().setFont(ThemeColors.FONT_H2);

JScrollPane tableScroll = new JScrollPane(cartTable);
tableScroll.setBorder(BorderFactory.createLineBorder(ThemeColors.BUTTON, 1));
tableScroll.getViewport().setBackground(ThemeColors.PANEL);

receiptArea = new JTextArea();
receiptArea.setEditable(false);
receiptArea.setBackground(ThemeColors.PANEL);
receiptArea.setForeground(ThemeColors.TEXT);
receiptArea.setFont(ThemeColors.FONT_MONO);
receiptArea.setBorder(BorderFactory.createEmptyBorder(14, 14, 14, 14));
receiptArea.setText("Receipt will appear here after checkout.");

JScrollPane receiptScroll = new JScrollPane(receiptArea);
receiptScroll.setPreferredSize(new Dimension(0, 190));
receiptScroll.setBorder(BorderFactory.createLineBorder(ThemeColors.BUTTON, 1));
receiptScroll.getViewport().setBackground(ThemeColors.PANEL);

panel.add(tableScroll, BorderLayout.CENTER);
panel.add(receiptScroll, BorderLayout.SOUTH);

return panel;
}

public void refreshProductList() {
productCombo.removeAllItems();

ArrayList<Product> products = inventoryManager.getAllProducts();

for (Product product : products) {
if (product.getQuantity() > 0) {
productCombo.addItem(product);
}
}
}

private void addToCart() {
Product selectedProduct = (Product) productCombo.getSelectedItem();

if (selectedProduct == null) {
JOptionPane.showMessageDialog(this,
"No product selected.",
"POS Error",
JOptionPane.WARNING_MESSAGE);
return;
}

String qtyText = quantityField.getText().trim();

if (qtyText.isEmpty()) {
JOptionPane.showMessageDialog(this,
"Please enter quantity.",
"POS Error",
JOptionPane.WARNING_MESSAGE);
return;
}

try {
int quantity = Integer.parseInt(qtyText);

if (quantity <= 0) {
JOptionPane.showMessageDialog(this,
"Quantity must be greater than 0.",
"Invalid Quantity",
JOptionPane.WARNING_MESSAGE);
return;
}

int quantityAlreadyInCart = getQuantityInCart(selectedProduct.getProductId());
int availableQuantity = selectedProduct.getQuantity();

if (quantity + quantityAlreadyInCart > availableQuantity) {
JOptionPane.showMessageDialog(this,
"Not enough stock. Available stock: " + availableQuantity + ", already in cart: " + quantityAlreadyInCart,
"Insufficient Stock",
JOptionPane.WARNING_MESSAGE);
return;
}

double subtotal = selectedProduct.getPrice() * quantity;
totalAmount += subtotal;

cartModel.addRow(new Object[]{
selectedProduct.getProductId(),
selectedProduct.getName(),
quantity,
String.format("%.2f", selectedProduct.getPrice()),
String.format("%.2f", subtotal)
});

totalLabel.setText(String.format("Total: PHP %.2f", totalAmount));
quantityField.setText("");

} catch (NumberFormatException ex) {
JOptionPane.showMessageDialog(this,
"Quantity must be a whole number.",
"Invalid Input",
JOptionPane.WARNING_MESSAGE);
}
}

private int getQuantityInCart(String productId) {
int totalQuantity = 0;

for (int i = 0; i < cartModel.getRowCount(); i++) {
String cartProductId = cartModel.getValueAt(i, 0).toString();

if (cartProductId.equalsIgnoreCase(productId)) {
totalQuantity += Integer.parseInt(cartModel.getValueAt(i, 2).toString());
}
}

return totalQuantity;
}

private void checkout() {
if (cartModel.getRowCount() == 0) {
JOptionPane.showMessageDialog(this,
"Cart is empty.",
"Checkout Error",
JOptionPane.WARNING_MESSAGE);
return;
}

String paymentText = paymentField.getText().trim();

if (paymentText.isEmpty()) {
JOptionPane.showMessageDialog(this,
"Please enter payment amount.",
"Checkout Error",
JOptionPane.WARNING_MESSAGE);
return;
}

try {
double payment = Double.parseDouble(paymentText);

if (payment < totalAmount) {
JOptionPane.showMessageDialog(this,
"Payment is not enough.",
"Payment Error",
JOptionPane.WARNING_MESSAGE);
return;
}

for (int i = 0; i < cartModel.getRowCount(); i++) {
String productId = cartModel.getValueAt(i, 0).toString();
int quantity = Integer.parseInt(cartModel.getValueAt(i, 2).toString());

inventoryManager.reduceQuantity(productId, quantity);
}

double change = payment - totalAmount;
changeLabel.setText(String.format("Change: PHP %.2f", change));

generateReceipt(payment, change);
cartModel.setRowCount(0);
totalAmount = 0.0;
totalLabel.setText("Total: PHP 0.00");
paymentField.setText("");

dashboard.refreshDashboard();
refreshProductList();

JOptionPane.showMessageDialog(this,
"Checkout completed successfully.",
"Success",
JOptionPane.INFORMATION_MESSAGE);

} catch (NumberFormatException ex) {
JOptionPane.showMessageDialog(this,
"Payment must be a valid number.",
"Invalid Payment",
JOptionPane.WARNING_MESSAGE);
}
}

private void generateReceipt(double payment, double change) {
String receipt = "";

receipt += "BLUE MART RECEIPT\n";
receipt += "Grocery Store\n";
receipt += "------------------------------\n";

for (int i = 0; i < cartModel.getRowCount(); i++) {
receipt += cartModel.getValueAt(i, 1).toString();
receipt += " x" + cartModel.getValueAt(i, 2).toString();
receipt += " = PHP " + cartModel.getValueAt(i, 4).toString();
receipt += "\n";
}

receipt += "------------------------------\n";
receipt += String.format("TOTAL: PHP %.2f\n", totalAmount);
receipt += String.format("PAYMENT: PHP %.2f\n", payment);
receipt += String.format("CHANGE: PHP %.2f\n", change);
receipt += "------------------------------\n";
receipt += "Thank you for shopping!\n";

receiptArea.setText(receipt);
}

private void clearCart() {
cartModel.setRowCount(0);
totalAmount = 0.0;

totalLabel.setText("Total: PHP 0.00");
changeLabel.setText("Change: PHP 0.00");

quantityField.setText("");
paymentField.setText("");
receiptArea.setText("Receipt will appear here after checkout.");
}

private JLabel makeLabel(String text) {
JLabel label = new JLabel(text);
label.setFont(ThemeColors.FONT_SMALL);
label.setForeground(ThemeColors.SUBTEXT);
label.setAlignmentX(Component.LEFT_ALIGNMENT);
return label;
}

private JLabel makeBigLabel(String text) {
JLabel label = new JLabel(text);
label.setFont(ThemeColors.FONT_H1);
label.setForeground(ThemeColors.PRIMARY);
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
