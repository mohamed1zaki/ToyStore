package com.toystore.ui;

import javax.swing.*;
import java.awt.*;

public class AboutPanel extends JPanel {

    public AboutPanel() {
        setLayout(new BorderLayout());
        setBackground(new Color(240, 248, 255));

        JPanel centerPanel = new JPanel(new GridBagLayout());
        centerPanel.setBackground(new Color(240, 248, 255));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridwidth = GridBagConstraints.REMAINDER;
        gbc.anchor = GridBagConstraints.CENTER;
        gbc.insets = new Insets(15, 20, 15, 20);

        JLabel titleLabel = new JLabel("About ToyStore");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 32));
        titleLabel.setForeground(new Color(70, 130, 180));
        centerPanel.add(titleLabel, gbc);

        JTextArea aboutText = new JTextArea();
        aboutText.setText(
                "ToyStore - Desktop E-Commerce Application\n\n" +
                "Course: Human-Computer Interaction / Java Swing\n\n" +
                "Project Description:\n" +
                "ToyStore is a desktop-based e-commerce application designed\n" +
                "following HCI principles. It provides an intuitive and playful\n" +
                "interface for browsing and purchasing children's toys.\n\n" +
                "Key Features:\n" +
                "• Friendly and colorful user interface\n" +
                "• Browse toys by category\n" +
                "• Shopping cart management\n" +
                "• Real-time feedback and confirmations\n" +
                "• Simple and intuitive navigation\n\n" +
                "HCI Principles Applied:\n" +
                "✓ Simplicity - Easy to use interface\n" +
                "✓ Consistency - Uniform design throughout\n" +
                "✓ Feedback - Immediate user feedback\n" +
                "✓ Error Prevention - Confirmation dialogs\n" +
                "✓ Visual Ergonomics - Pleasant color schemes\n\n" +
                "Version: 1.0\n" +
                "Developed with Java Swing"
        );
        aboutText.setFont(new Font("Arial", Font.PLAIN, 14));
        aboutText.setMargin(new java.awt.Insets(10, 10, 10, 10));
        aboutText.setEditable(false);
        aboutText.setOpaque(false);
        aboutText.setForeground(new Color(50, 50, 50));

        centerPanel.add(aboutText, gbc);

        // Panel avec icônes de jouets
        JPanel logoPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 10));
        logoPanel.setOpaque(false);
        
        // Charger et afficher les icônes
        String[] iconPaths = {""};
        for (String iconName : iconPaths) {
            try {
                ImageIcon icon = new ImageIcon("resources/icons/" + iconName);
                Image scaledImage = icon.getImage().getScaledInstance(50, 50, Image.SCALE_SMOOTH);
                JLabel iconLabel = new JLabel(new ImageIcon(scaledImage));
                logoPanel.add(iconLabel);
            } catch (Exception e) {
                System.err.println("Erreur de chargement de l'icône: " + iconName);
            }
        }

        centerPanel.add(logoPanel, gbc);

        add(centerPanel, BorderLayout.CENTER);
    }
}