package bluemart;

import javax.swing.*;
import javax.swing.table.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

public class InventoryPanel extends JPanel {

private JTable table;
private DefaultTableModel tableModel;

private JTextField idField, nameField, categoryField, qtyField,
priceField, supplierField, expiryField, searchField;

private final DashboardFrame dashboard;
private final InventoryManager manager = InventoryManager.getInstance();

private static final String[] COLUMNS = {
"Product ID", "Name", "Category", "Quantity", "Price (₱)", "Supplier", "Expiry Date"
};

public InventoryPanel(DashboardFrame dashboard) {
this.dashboard = dashboard;
setLayout(new BorderLayout(0, 0));
setBackground(ThemeColors.BG);
setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
buildUI();
refreshTable(null);
}

private void buildUI() {

JPanel headerRow = new JPanel(new BorderLayout());
headerRow.setOpaque(false);
headerRow.setBorder(BorderFactory.createEmptyBorder(0, 0, 16, 0));

JLabel title = new JLabel("Inventory Management");
title.setFont(new Font("Arial", Font.BOLD, 22));
title.setForeground(ThemeColors.TEXT);

JPanel searchBar = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 0));
searchBar.setOpaque(false);
searchField = makeField(200);
searchField.putClientProperty("hint", "Search products...");

JButton searchBtn = makeButton("Search", ThemeColors.BUTTON);
JButton showAllBtn = makeButton("Show All", new Color(50, 80, 120));

searchBtn.addActionListener(new ActionListener() {
@Override public void actionPerformed(ActionEvent e) {
refreshTable(searchField.getText().trim());
}
});
showAllBtn.addActionListener(new ActionListener() {
@Override public void actionPerformed(ActionEvent e) {
searchField.setText("");
refreshTable(null);
}
});
searchField.addKeyListener(new KeyAdapter() {
@Override public void keyPressed(KeyEvent e) {
if (e.getKeyCode() == KeyEvent.VK_ENTER)
refreshTable(searchField.getText().trim());
}
});

searchBar.add(searchField);
searchBar.add(searchBtn);
searchBar.add(showAllBtn);

headerRow.add(title, BorderLayout.WEST);
headerRow.add(searchBar, BorderLayout.EAST);

tableModel = new DefaultTableModel(COLUMNS, 0) {
@Override public boolean isCellEditable(int r, int c) { return false; }
};

table = new JTable(tableModel);
styleTable(table);

table.getSelectionModel().addListSelectionListener(e -> {
if (!e.getValueIsAdjusting() && table.getSelectedRow() >= 0) {
int row = table.getSelectedRow();
idField.setText(tableModel.getValueAt(row, 0).toString());
nameField.setText(tableModel.getValueAt(row, 1).toString());
categoryField.setText(tableModel.getValueAt(row, 2).toString());
qtyField.setText(tableModel.getValueAt(row, 3).toString());
priceField.setText(tableModel.getValueAt(row, 4).toString());
supplierField.setText(tableModel.getValueAt(row, 5).toString());
expiryField.setText(tableModel.getValueAt(row, 6).toString());
}
});

JScrollPane scrollPane = new JScrollPane(table);
scrollPane.setBackground(ThemeColors.PANEL);
scrollPane.setBorder(BorderFactory.createLineBorder(ThemeColors.BUTTON, 1));
scrollPane.getViewport().setBackground(ThemeColors.PANEL);

JPanel formPanel = buildFormPanel();
formPanel.setPreferredSize(new Dimension(280, 0));

JLabel warningLbl = new JLabel(" \u26a0 Rows highlighted in orange = low stock (qty < 10)");
warningLbl.setFont(ThemeColors.FONT_SMALL);
warningLbl.setForeground(ThemeColors.WARNING);
warningLbl.setBorder(BorderFactory.createEmptyBorder(8, 0, 0, 0));

JPanel center = new JPanel(new BorderLayout(12, 0));
center.setOpaque(false);
center.add(scrollPane, BorderLayout.CENTER);
center.add(formPanel, BorderLayout.EAST);

add(headerRow, BorderLayout.NORTH);
add(center, BorderLayout.CENTER);
add(warningLbl, BorderLayout.SOUTH);
}

private JPanel buildFormPanel() {
JPanel panel = new JPanel();
panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
panel.setBackground(ThemeColors.PANEL);
panel.setBorder(BorderFactory.createCompoundBorder(
BorderFactory.createLineBorder(ThemeColors.BUTTON, 1),
BorderFactory.createEmptyBorder(16, 14, 16, 14)));

JLabel formTitle = new JLabel("Product Details");
formTitle.setFont(ThemeColors.FONT_H2);
formTitle.setForeground(ThemeColors.PRIMARY);
formTitle.setAlignmentX(Component.LEFT_ALIGNMENT);

idField = makeField(0);
nameField = makeField(0);
categoryField = makeField(0);
qtyField = makeField(0);
priceField = makeField(0);
supplierField = makeField(0);
expiryField = makeField(0);

String[] cats = {"Grains", "Canned Goods", "Instant Food", "Dairy & Eggs",
"Condiments", "Beverages", "Household", "Personal Care", "Others"};
JComboBox<String> catCombo = new JComboBox<String>(cats);
styleCombo(catCombo);
categoryField.setText((String) catCombo.getSelectedItem());

catCombo.addActionListener(new ActionListener() {
@Override public void actionPerformed(ActionEvent e) {
categoryField.setText((String) catCombo.getSelectedItem());
}
});

JButton addBtn = makeButton("Add Product", ThemeColors.SUCCESS);
JButton updateBtn = makeButton("Update Product", ThemeColors.BUTTON);
JButton deleteBtn = makeButton("Delete Product", ThemeColors.DANGER);
JButton clearBtn = makeButton("Clear Fields", new Color(50, 70, 100));

addBtn.setMaximumSize(new Dimension(Integer.MAX_VALUE, 38));
updateBtn.setMaximumSize(new Dimension(Integer.MAX_VALUE, 38));
deleteBtn.setMaximumSize(new Dimension(Integer.MAX_VALUE, 38));
clearBtn.setMaximumSize(new Dimension(Integer.MAX_VALUE, 38));

addBtn.addActionListener(new ActionListener() {
@Override public void actionPerformed(ActionEvent e) { doAdd(); }
});
updateBtn.addActionListener(new ActionListener() {
@Override public void actionPerformed(ActionEvent e) { doUpdate(); }
});
deleteBtn.addActionListener(new ActionListener() {
@Override public void actionPerformed(ActionEvent e) { doDelete(); }
});
clearBtn.addActionListener(new ActionListener() {
@Override public void actionPerformed(ActionEvent e) { clearForm(); }
});

panel.add(formTitle);
panel.add(Box.createVerticalStrut(12));
panel.add(formRow("Product ID", idField));
panel.add(Box.createVerticalStrut(8));
panel.add(formRow("Product Name", nameField));
panel.add(Box.createVerticalStrut(8));
panel.add(formRow("Category", categoryField));
panel.add(Box.createVerticalStrut(4));
panel.add(catCombo);
panel.add(Box.createVerticalStrut(8));
panel.add(formRow("Quantity", qtyField));
panel.add(Box.createVerticalStrut(8));
panel.add(formRow("Price (₱)", priceField));
panel.add(Box.createVerticalStrut(8));
panel.add(formRow("Supplier", supplierField));
panel.add(Box.createVerticalStrut(8));
panel.add(formRow("Expiry Date", expiryField));
panel.add(Box.createVerticalStrut(4));
JLabel expiryHint = new JLabel(" Format: YYYY-MM-DD");
expiryHint.setFont(ThemeColors.FONT_SMALL);
expiryHint.setForeground(ThemeColors.MUTED);
expiryHint.setAlignmentX(Component.LEFT_ALIGNMENT);
panel.add(expiryHint);
panel.add(Box.createVerticalStrut(14));
panel.add(addBtn);
panel.add(Box.createVerticalStrut(6));
panel.add(updateBtn);
panel.add(Box.createVerticalStrut(6));
panel.add(deleteBtn);
panel.add(Box.createVerticalStrut(6));
panel.add(clearBtn);

return panel;
}

private void doAdd() {
if (!validateForm()) return;

String id = idField.getText().trim();
if (manager.idExists(id)) {
JOptionPane.showMessageDialog(this,
"Product ID \"" + id + "\" already exists.", "Duplicate ID",
JOptionPane.WARNING_MESSAGE);
return;
}

Product p = buildProductFromForm();
manager.addProduct(p);
refreshTable(null);
clearForm();
dashboard.refreshDashboard();
JOptionPane.showMessageDialog(this, "Product added successfully!", "Success",
JOptionPane.INFORMATION_MESSAGE);
}

private void doUpdate() {
if (!validateForm()) return;
String id = idField.getText().trim();
if (!manager.idExists(id)) {
JOptionPane.showMessageDialog(this,
"Product ID \"" + id + "\" not found.", "Not Found",
JOptionPane.WARNING_MESSAGE);
return;
}
manager.updateProduct(buildProductFromForm());
refreshTable(null);
clearForm();
dashboard.refreshDashboard();
JOptionPane.showMessageDialog(this, "Product updated successfully!", "Success",
JOptionPane.INFORMATION_MESSAGE);
}

private void doDelete() {
String id = idField.getText().trim();
if (id.isEmpty()) {
JOptionPane.showMessageDialog(this,
"Please select a product from the table first.",
"No Selection", JOptionPane.WARNING_MESSAGE);
return;
}
int confirm = JOptionPane.showConfirmDialog(this,
"Delete product \"" + id + "\"? This cannot be undone.",
"Confirm Delete", JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE);
if (confirm != JOptionPane.YES_OPTION) return;

if (manager.deleteProduct(id)) {
refreshTable(null);
clearForm();
dashboard.refreshDashboard();
JOptionPane.showMessageDialog(this, "Product deleted.", "Deleted",
JOptionPane.INFORMATION_MESSAGE);
} else {
JOptionPane.showMessageDialog(this, "Product not found.", "Error",
JOptionPane.ERROR_MESSAGE);
}
}

private boolean validateForm() {
if (idField.getText().trim().isEmpty() || nameField.getText().trim().isEmpty()
|| qtyField.getText().trim().isEmpty() || priceField.getText().trim().isEmpty()) {
JOptionPane.showMessageDialog(this,
"Product ID, Name, Quantity, and Price are required.",
"Validation Error", JOptionPane.WARNING_MESSAGE);
return false;
}
try {
int qty = Integer.parseInt(qtyField.getText().trim());
if (qty < 0) throw new NumberFormatException();
} catch (NumberFormatException ex) {
JOptionPane.showMessageDialog(this, "Quantity must be a whole number (0 or more).",
"Validation Error", JOptionPane.WARNING_MESSAGE);
return false;
}
try {
Double.parseDouble(priceField.getText().trim());
} catch (NumberFormatException ex) {
JOptionPane.showMessageDialog(this, "Price must be a valid number.",
"Validation Error", JOptionPane.WARNING_MESSAGE);
return false;
}
return true;
}

private Product buildProductFromForm() {
return new Product(
idField.getText().trim(),
nameField.getText().trim(),
categoryField.getText().trim(),
Integer.parseInt(qtyField.getText().trim()),
Double.parseDouble(priceField.getText().trim()),
supplierField.getText().trim(),
expiryField.getText().trim()
);
}

private void clearForm() {
idField.setText("");
nameField.setText("");
categoryField.setText("");
qtyField.setText("");
priceField.setText("");
supplierField.setText("");
expiryField.setText("");
table.clearSelection();
}


public void refreshTable(String keyword) {
tableModel.setRowCount(0);
ArrayList<Product> list = (keyword == null || keyword.isEmpty())
? manager.getAllProducts()
: manager.search(keyword);

for (Product p : list) {
tableModel.addRow(new Object[]{
p.getProductId(), p.getName(), p.getCategory(),
p.getQuantity(), String.format("%.2f", p.getPrice()),
p.getSupplier(), p.getExpiryDate()
});
}

table.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
@Override
public Component getTableCellRendererComponent(
JTable t, Object value, boolean sel, boolean focus, int row, int col) {

super.getTableCellRendererComponent(t, value, sel, focus, row, col);
setOpaque(true);

int qty = 0;
try { qty = Integer.parseInt(tableModel.getValueAt(row, 3).toString()); }
catch (Exception ignored) {}

if (sel) {
setBackground(ThemeColors.TABLE_SEL);
setForeground(ThemeColors.TEXT);
} else if (qty < 10 && qty >= 0) {
setBackground(ThemeColors.WARN_BG);
setForeground(ThemeColors.WARNING);
} else {
setBackground(row % 2 == 0 ? ThemeColors.ROW_EVEN : ThemeColors.ROW_ODD);
setForeground(ThemeColors.TEXT);
}
setBorder(BorderFactory.createEmptyBorder(0, 8, 0, 8));
return this;
}
});
}

private void styleTable(JTable t) {
t.setBackground(ThemeColors.PANEL);
t.setForeground(ThemeColors.TEXT);
t.setGridColor(new Color(28, 50, 80));
t.setRowHeight(30);
t.setFont(ThemeColors.FONT_BODY);
t.setSelectionBackground(ThemeColors.TABLE_SEL);
t.setSelectionForeground(ThemeColors.TEXT);
t.setShowHorizontalLines(true);
t.setShowVerticalLines(false);
t.setFillsViewportHeight(true);
t.getTableHeader().setBackground(ThemeColors.TABLE_HDR);
t.getTableHeader().setForeground(ThemeColors.TEXT);
t.getTableHeader().setFont(ThemeColors.FONT_H2);
t.getTableHeader().setReorderingAllowed(false);
t.setAutoResizeMode(JTable.AUTO_RESIZE_ALL_COLUMNS);
}

private JTextField makeField(int width) {
JTextField tf = new JTextField();
tf.setFont(ThemeColors.FONT_BODY);
tf.setBackground(ThemeColors.FIELD_BG);
tf.setForeground(ThemeColors.TEXT);
tf.setCaretColor(ThemeColors.PRIMARY);
tf.setBorder(BorderFactory.createCompoundBorder(
BorderFactory.createLineBorder(ThemeColors.BUTTON, 1),
BorderFactory.createEmptyBorder(6, 10, 6, 10)));
if (width > 0) tf.setPreferredSize(new Dimension(width, 34));
tf.setMaximumSize(new Dimension(Integer.MAX_VALUE, 34));
tf.setAlignmentX(Component.LEFT_ALIGNMENT);
return tf;
}

private void styleCombo(JComboBox<String> cb) {
cb.setFont(ThemeColors.FONT_BODY);
cb.setBackground(ThemeColors.FIELD_BG);
cb.setForeground(ThemeColors.TEXT);
cb.setMaximumSize(new Dimension(Integer.MAX_VALUE, 34));
cb.setAlignmentX(Component.LEFT_ALIGNMENT);
}

private JButton makeButton(String text, Color bg) {
JButton btn = new JButton(text);
btn.setFont(ThemeColors.FONT_BODY);
btn.setBackground(bg);
btn.setForeground(ThemeColors.TEXT);
btn.setBorder(BorderFactory.createEmptyBorder(8, 12, 8, 12));
btn.setFocusPainted(false);
btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
btn.setOpaque(true);
btn.setAlignmentX(Component.LEFT_ALIGNMENT);
btn.addMouseListener(new MouseAdapter() {
Color orig = bg;
@Override public void mouseEntered(MouseEvent e) { btn.setBackground(orig.brighter()); }
@Override public void mouseExited(MouseEvent e) { btn.setBackground(orig); }
});
return btn;
}


private JPanel formRow(String labelText, JComponent field) {
JPanel row = new JPanel();
row.setLayout(new BoxLayout(row, BoxLayout.Y_AXIS));
row.setOpaque(false);
JLabel lbl = new JLabel(labelText);
lbl.setFont(ThemeColors.FONT_SMALL);
lbl.setForeground(ThemeColors.SUBTEXT);
lbl.setAlignmentX(Component.LEFT_ALIGNMENT);
field.setAlignmentX(Component.LEFT_ALIGNMENT);
row.add(lbl);
row.add(Box.createVerticalStrut(3));
row.add(field);
row.setMaximumSize(new Dimension(Integer.MAX_VALUE, 58));
return row;
}
}
