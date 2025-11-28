package com.toystore.ui;

import javax.swing.*;
import java.awt.*;

public class HomePanel extends JPanel {

    public HomePanel() {
        setLayout(new BorderLayout());
        setBackground(new Color(255, 240, 245));

        JPanel centerPanel = new JPanel(new GridBagLayout());
        centerPanel.setOpaque(false);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridwidth = GridBagConstraints.REMAINDER;
        gbc.anchor = GridBagConstraints.CENTER;
        gbc.insets = new Insets(10, 0, 10, 0);

        // Logo/icône en haut
        try {
            ImageIcon logoIcon = new ImageIcon("resources/icons/toystore.png");
            Image scaledLogo = logoIcon.getImage().getScaledInstance(120, 120, Image.SCALE_SMOOTH);
            JLabel logoLabel = new JLabel(new ImageIcon(scaledLogo));
            centerPanel.add(logoLabel, gbc);
        } catch (Exception e) {
            System.err.println("Erreur de chargement du logo");
        }

        JLabel titleLabel = new JLabel("Welcome to ToyStore!");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 42));
        titleLabel.setForeground(new Color(255, 105, 180));
        centerPanel.add(titleLabel, gbc);

        JLabel subtitleLabel = new JLabel("Your Magical Toy Shopping Experience");
        subtitleLabel.setFont(new Font("Arial", Font.PLAIN, 24));
        subtitleLabel.setForeground(new Color(100, 149, 237));
        centerPanel.add(subtitleLabel, gbc);

        gbc.insets = new Insets(30, 0, 10, 0);
        JLabel instructionLabel = new JLabel("<html><div style='text-align: center;'>" +
                "Browse our amazing collection of toys!<br>" +
                "Click on 'Toys' to start shopping</div></html>");
        instructionLabel.setFont(new Font("Arial", Font.PLAIN, 18));
        instructionLabel.setForeground(new Color(70, 70, 70));
        centerPanel.add(instructionLabel, gbc);

        add(centerPanel, BorderLayout.CENTER);

        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        bottomPanel.setOpaque(false);
        JLabel footerLabel = new JLabel("Happy Shopping!");
        footerLabel.setFont(new Font("Arial", Font.ITALIC, 16));
        footerLabel.setForeground(new Color(148, 0, 211));
        bottomPanel.add(footerLabel);

        add(bottomPanel, BorderLayout.SOUTH);
    }
}