package com.toystore.ui;

import com.toystore.models.CartItem;
import com.toystore.models.ShoppingCart;

import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class CartPanel extends JPanel {
    private ShoppingCart cart;
    private DefaultTableModel tableModel;
    private JTable cartTable;
    private JLabel totalLabel;

    public CartPanel(ShoppingCart cart) {
        this.cart = cart;

        setLayout(new BorderLayout(10, 10));
        setBackground(new Color(245, 255, 250));

        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.setBackground(new Color(245, 255, 250));
        topPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // Titre avec icône
        JPanel titlePanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        titlePanel.setOpaque(false);
        
        try {
            ImageIcon cartIcon = new ImageIcon("resources/icons/cart.png");
            Image scaledCart = cartIcon.getImage().getScaledInstance(32, 32, Image.SCALE_SMOOTH);
            JLabel iconLabel = new JLabel(new ImageIcon(scaledCart));
            titlePanel.add(iconLabel);
        } catch (Exception e) {
            System.err.println("Erreur de chargement de l'icône cart.png");
        }
        
        JLabel titleLabel = new JLabel("Shopping Cart");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 28));
        titlePanel.add(titleLabel);
        
        topPanel.add(titlePanel, BorderLayout.WEST);
        add(topPanel, BorderLayout.NORTH);

        String[] columnNames = {"Toy Name", "Price", "Quantity", "Subtotal", "Action"};
        tableModel = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return column == 4;
            }
        };

        cartTable = new JTable(tableModel);
        cartTable.setFont(new Font("Arial", Font.PLAIN, 14));
        cartTable.setRowHeight(40);
        cartTable.getTableHeader().setFont(new Font("Arial", Font.BOLD, 14));
        cartTable.getTableHeader().setBackground(new Color(100, 149, 237));

        DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
        centerRenderer.setHorizontalAlignment(JLabel.CENTER);
        for (int i = 0; i < cartTable.getColumnCount(); i++) {
            cartTable.getColumnModel().getColumn(i).setCellRenderer(centerRenderer);
        }

        cartTable.getColumn("Action").setCellRenderer(new ButtonRenderer());
        cartTable.getColumn("Action").setCellEditor(new ButtonEditor(new JCheckBox()));

        JScrollPane scrollPane = new JScrollPane(cartTable);
        add(scrollPane, BorderLayout.CENTER);

        JPanel bottomPanel = new JPanel(new BorderLayout(10, 10));
        bottomPanel.setBackground(new Color(245, 255, 250));
        bottomPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JPanel totalPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        totalPanel.setOpaque(false);

        totalLabel = new JLabel("Total: دج0.00");
        totalLabel.setFont(new Font("Arial", Font.BOLD, 24));
        totalLabel.setForeground(new Color(220, 20, 60));
        totalPanel.add(totalLabel);

        bottomPanel.add(totalPanel, BorderLayout.NORTH);

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        buttonPanel.setOpaque(false);

        JButton clearButton = new JButton("Clear Cart");
        clearButton.setFont(new Font("Arial", Font.BOLD, 14));
        clearButton.addActionListener(e -> clearCart());

        JButton confirmButton = new JButton("Confirm Purchase");
        confirmButton.setFont(new Font("Arial", Font.BOLD, 14));
        confirmButton.addActionListener(e -> confirmPurchase());

        buttonPanel.add(clearButton);
        buttonPanel.add(confirmButton);

        bottomPanel.add(buttonPanel, BorderLayout.SOUTH);
        add(bottomPanel, BorderLayout.SOUTH);
    }

    public void refreshCart() {
        tableModel.setRowCount(0);

        for (CartItem item : cart.getItems()) {
            Object[] rowData = {
                    item.getToy().getName(),
                    "دج" + String.format("%.2f", item.getToy().getPrice()),
                    item.getQuantity(),
                    "دج" + String.format("%.2f", item.getSubtotal()),
                    "Remove"
            };
            tableModel.addRow(rowData);
        }

        totalLabel.setText("Total: دج" + String.format("%.2f", cart.getTotal()));
    }

    private void clearCart() {
        if (cart.getItems().isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Your cart is already empty!",
                    "Information",
                    JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        int result = JOptionPane.showConfirmDialog(this,
                "Are you sure you want to clear the cart?",
                "Confirm Clear",
                JOptionPane.YES_NO_OPTION);

        if (result == JOptionPane.YES_OPTION) {
            cart.clear();
            refreshCart();
            JOptionPane.showMessageDialog(this,
                    "Cart cleared successfully!",
                    "Success",
                    JOptionPane.INFORMATION_MESSAGE);
        }
    }

    private void confirmPurchase() {
        if (cart.getItems().isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Your cart is empty! Add some toys first.",
                    "Empty Cart",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        StringBuilder receipt = new StringBuilder();
        receipt.append("========== RECEIPT ==========\n\n");

        for (CartItem item : cart.getItems()) {
            receipt.append(String.format("%-20s x%d\n", item.getToy().getName(), item.getQuantity()));
            receipt.append(String.format("  دج%.2f x %d = دج%.2f\n\n",
                    item.getToy().getPrice(), item.getQuantity(), item.getSubtotal()));
        }

        receipt.append("=============================\n");
        receipt.append(String.format("TOTAL: دج%.2f\n", cart.getTotal()));
        receipt.append("=============================\n\n");
        receipt.append("Thank you for shopping with ToyStore!\n");
        receipt.append("Have a wonderful day!");

        JTextArea textArea = new JTextArea(receipt.toString());
        textArea.setEditable(false);
        textArea.setFont(new Font("Monospaced", Font.PLAIN, 12));

        JOptionPane.showMessageDialog(this,
                new JScrollPane(textArea),
                "Purchase Confirmed",
                JOptionPane.INFORMATION_MESSAGE);

        cart.clear();
        refreshCart();
    }

    class ButtonRenderer extends JButton implements javax.swing.table.TableCellRenderer {
        public ButtonRenderer() {
            setOpaque(true);
        }

        @Override
        public Component getTableCellRendererComponent(JTable table, Object value,
                                                       boolean isSelected, boolean hasFocus,
                                                       int row, int column) {
            setText((value == null) ? "Remove" : value.toString());
            setBackground(new Color(220, 20, 60));
            
            setFont(new Font("Arial", Font.BOLD, 12));
            return this;
        }
    }

    class ButtonEditor extends DefaultCellEditor {
        private JButton button;
        private String label;
        private boolean isPushed;
        private int currentRow;

        public ButtonEditor(JCheckBox checkBox) {
            super(checkBox);
            button = new JButton();
            button.setOpaque(true);
            button.setBackground(new Color(220, 20, 60));
            button.setForeground(Color.WHITE);
            button.setFont(new Font("Arial", Font.BOLD, 12));
            button.addActionListener(e -> fireEditingStopped());
        }

        @Override
        public Component getTableCellEditorComponent(JTable table, Object value,
                                                     boolean isSelected, int row, int column) {
            label = (value == null) ? "Remove" : value.toString();
            button.setText(label);
            isPushed = true;
            currentRow = row;
            return button;
        }

        @Override
        public Object getCellEditorValue() {
            if (isPushed) {
                String toyName = (String) tableModel.getValueAt(currentRow, 0);
                cart.getItems().stream()
                        .filter(item -> item.getToy().getName().equals(toyName))
                        .findFirst()
                        .ifPresent(item -> cart.removeToy(item.getToy()));
                refreshCart();
            }
            isPushed = false;
            return label;
        }

        @Override
        public boolean stopCellEditing() {
            isPushed = false;
            return super.stopCellEditing();
        }
    }
}