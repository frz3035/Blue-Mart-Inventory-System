package bluemart;

import javax.swing.*;
import javax.swing.table.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

public class SupplierPanel extends JPanel {

private JTable table;
private DefaultTableModel tableModel;

private JTextField idField, nameField, contactField,
emailField, productField, addressField, searchField;

private final DashboardFrame dashboard;
private final SupplierManager manager = SupplierManager.getInstance();

private static final String[] COLUMNS = {
"Supplier ID", "Name", "Contact No.", "Email", "Product Supplied", "Address"
};

public SupplierPanel(DashboardFrame dashboard) {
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

JLabel title = new JLabel("Supplier Management");
title.setFont(new Font("Arial", Font.BOLD, 22));
title.setForeground(ThemeColors.TEXT);

JPanel searchBar = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 0));
searchBar.setOpaque(false);
searchField = makeField(200);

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
contactField.setText(tableModel.getValueAt(row, 2).toString());
emailField.setText(tableModel.getValueAt(row, 3).toString());
productField.setText(tableModel.getValueAt(row, 4).toString());
addressField.setText(tableModel.getValueAt(row, 5).toString());
}
});

JScrollPane scroll = new JScrollPane(table);
scroll.setBorder(BorderFactory.createLineBorder(ThemeColors.BUTTON, 1));
scroll.getViewport().setBackground(ThemeColors.PANEL);

JPanel formPanel = buildFormPanel();
formPanel.setPreferredSize(new Dimension(280, 0));

JPanel center = new JPanel(new BorderLayout(12, 0));
center.setOpaque(false);
center.add(scroll, BorderLayout.CENTER);
center.add(formPanel, BorderLayout.EAST);

add(headerRow, BorderLayout.NORTH);
add(center, BorderLayout.CENTER);
}

private JPanel buildFormPanel() {
JPanel panel = new JPanel();
panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
panel.setBackground(ThemeColors.PANEL);
panel.setBorder(BorderFactory.createCompoundBorder(
BorderFactory.createLineBorder(ThemeColors.BUTTON, 1),
BorderFactory.createEmptyBorder(16, 14, 16, 14)));

JLabel formTitle = new JLabel("Supplier Details");
formTitle.setFont(ThemeColors.FONT_H2);
formTitle.setForeground(ThemeColors.PRIMARY);
formTitle.setAlignmentX(Component.LEFT_ALIGNMENT);

idField = makeField(0);
nameField = makeField(0);
contactField = makeField(0);
emailField = makeField(0);
productField = makeField(0);
addressField = makeField(0);

JButton addBtn = makeButton("Add Supplier", ThemeColors.SUCCESS);
JButton updateBtn = makeButton("Update Supplier", ThemeColors.BUTTON);
JButton deleteBtn = makeButton("Delete Supplier", ThemeColors.DANGER);
JButton clearBtn = makeButton("Clear Fields", new Color(50, 70, 100));

for (JButton btn : new JButton[]{addBtn, updateBtn, deleteBtn, clearBtn})
btn.setMaximumSize(new Dimension(Integer.MAX_VALUE, 38));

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
panel.add(formRow("Supplier ID", idField));
panel.add(Box.createVerticalStrut(8));
panel.add(formRow("Supplier Name", nameField));
panel.add(Box.createVerticalStrut(8));
panel.add(formRow("Contact Number", contactField));
panel.add(Box.createVerticalStrut(8));
panel.add(formRow("Email Address", emailField));
panel.add(Box.createVerticalStrut(8));
panel.add(formRow("Product Supplied", productField));
panel.add(Box.createVerticalStrut(8));
panel.add(formRow("Address", addressField));
panel.add(Box.createVerticalStrut(16));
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
"Supplier ID \"" + id + "\" already exists.", "Duplicate ID",
JOptionPane.WARNING_MESSAGE);
return;
}
manager.addSupplier(buildFromForm());
refreshTable(null);
clearForm();
dashboard.refreshDashboard();
JOptionPane.showMessageDialog(this, "Supplier added!", "Success",
JOptionPane.INFORMATION_MESSAGE);
}

private void doUpdate() {
if (!validateForm()) return;
String id = idField.getText().trim();
if (!manager.idExists(id)) {
JOptionPane.showMessageDialog(this,
"Supplier ID \"" + id + "\" not found.", "Not Found",
JOptionPane.WARNING_MESSAGE);
return;
}
manager.updateSupplier(buildFromForm());
refreshTable(null);
clearForm();
dashboard.refreshDashboard();
JOptionPane.showMessageDialog(this, "Supplier updated!", "Success",
JOptionPane.INFORMATION_MESSAGE);
}

private void doDelete() {
String id = idField.getText().trim();
if (id.isEmpty()) {
JOptionPane.showMessageDialog(this,
"Please select a supplier from the table first.",
"No Selection", JOptionPane.WARNING_MESSAGE);
return;
}
int confirm = JOptionPane.showConfirmDialog(this,
"Delete supplier \"" + id + "\"?",
"Confirm Delete", JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE);
if (confirm != JOptionPane.YES_OPTION) return;

if (manager.deleteSupplier(id)) {
refreshTable(null);
clearForm();
dashboard.refreshDashboard();
JOptionPane.showMessageDialog(this, "Supplier deleted.", "Deleted",
JOptionPane.INFORMATION_MESSAGE);
}
}

private boolean validateForm() {
if (idField.getText().trim().isEmpty() || nameField.getText().trim().isEmpty()) {
JOptionPane.showMessageDialog(this,
"Supplier ID and Name are required.",
"Validation Error", JOptionPane.WARNING_MESSAGE);
return false;
}
return true;
}

private Supplier buildFromForm() {
return new Supplier(
idField.getText().trim(),
nameField.getText().trim(),
contactField.getText().trim(),
emailField.getText().trim(),
productField.getText().trim(),
addressField.getText().trim()
);
}

private void clearForm() {
idField.setText(""); nameField.setText(""); contactField.setText("");
emailField.setText(""); productField.setText(""); addressField.setText("");
table.clearSelection();
}

public void refreshTable(String keyword) {
tableModel.setRowCount(0);
ArrayList<Supplier> list = (keyword == null || keyword.isEmpty())
? manager.getAllSuppliers()
: manager.search(keyword);

for (Supplier s : list) {
tableModel.addRow(new Object[]{
s.getSupplierId(), s.getName(), s.getContactNumber(),
s.getEmail(), s.getProductSupplied(), s.getAddress()
});
}

table.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
@Override
public Component getTableCellRendererComponent(
JTable t, Object val, boolean sel, boolean foc, int row, int col) {
super.getTableCellRendererComponent(t, val, sel, foc, row, col);
setOpaque(true);
if (sel) {
setBackground(ThemeColors.TABLE_SEL);
setForeground(ThemeColors.TEXT);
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
t.setBackground(ThemeColors.PANEL); t.setForeground(ThemeColors.TEXT);
t.setGridColor(new Color(28, 50, 80)); t.setRowHeight(30);
t.setFont(ThemeColors.FONT_BODY);
t.setSelectionBackground(ThemeColors.TABLE_SEL);
t.setSelectionForeground(ThemeColors.TEXT);
t.setShowHorizontalLines(true); t.setShowVerticalLines(false);
t.setFillsViewportHeight(true);
t.getTableHeader().setBackground(ThemeColors.TABLE_HDR);
t.getTableHeader().setForeground(ThemeColors.TEXT);
t.getTableHeader().setFont(ThemeColors.FONT_H2);
t.getTableHeader().setReorderingAllowed(false);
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

private JButton makeButton(String text, Color bg) {
JButton btn = new JButton(text);
btn.setFont(ThemeColors.FONT_BODY);
btn.setBackground(bg); btn.setForeground(ThemeColors.TEXT);
btn.setBorder(BorderFactory.createEmptyBorder(8, 12, 8, 12));
btn.setFocusPainted(false);
btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
btn.setOpaque(true); btn.setAlignmentX(Component.LEFT_ALIGNMENT);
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
