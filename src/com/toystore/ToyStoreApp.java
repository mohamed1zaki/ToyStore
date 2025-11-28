package com.toystore;

import com.toystore.models.ShoppingCart;
import com.toystore.ui.*;

import javax.swing.*;
import java.awt.*;

public class ToyStoreApp extends JFrame {
    private ShoppingCart cart;
    private CardLayout cardLayout;
    private JPanel mainPanel;
    private CartPanel cartPanel;
    private ToysPanel toysPanel;
    private JButton cartButton;

    public ToyStoreApp() {
        cart = new ShoppingCart();

        setTitle("ToyStore - Your Magical Toy Shopping Experience");
        setSize(1000, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel topPanel = createNavigationPanel();
        add(topPanel, BorderLayout.NORTH);

        cardLayout = new CardLayout();
        mainPanel = new JPanel(cardLayout);

        HomePanel homePanel = new HomePanel();
        toysPanel = new ToysPanel(cart);
        cartPanel = new CartPanel(cart);
        AboutPanel aboutPanel = new AboutPanel();

        toysPanel.setCartUpdateCallback(() -> updateCartButton());

        mainPanel.add(homePanel, "Home");
        mainPanel.add(toysPanel, "Toys");
        mainPanel.add(cartPanel, "Cart");
        mainPanel.add(aboutPanel, "About");

        add(mainPanel, BorderLayout.CENTER);

        updateCartButton();
    }

    private JPanel createNavigationPanel() {
        JPanel navPanel = new JPanel(new BorderLayout());
        navPanel.setBackground(new Color(100, 149, 237));
        navPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        buttonPanel.setOpaque(false);

        JButton homeButton = createNavButton("Home", "resources/icons/home.png");
        JButton toysButton = createNavButton("Toys", "resources/icons/toys.png");
        cartButton = createNavButton("Cart (0)", "resources/icons/cart.png");
        JButton aboutButton = createNavButton("About Us", "resources/icons/about.png");

        homeButton.addActionListener(e -> cardLayout.show(mainPanel, "Home"));
        toysButton.addActionListener(e -> cardLayout.show(mainPanel, "Toys"));
        cartButton.addActionListener(e -> {
            cartPanel.refreshCart();
            cardLayout.show(mainPanel, "Cart");
        });
        aboutButton.addActionListener(e -> cardLayout.show(mainPanel, "About"));

        buttonPanel.add(homeButton);
        buttonPanel.add(toysButton);
        buttonPanel.add(cartButton);
        buttonPanel.add(aboutButton);

        navPanel.add(buttonPanel, BorderLayout.WEST);

        JLabel appTitle = new JLabel("ToyStore");
        appTitle.setFont(new Font("Arial", Font.BOLD, 24));
        appTitle.setForeground(Color.WHITE);
        navPanel.add(appTitle, BorderLayout.EAST);

        return navPanel;
    }

    private JButton createNavButton(String text, String iconPath) {
        JButton button = new JButton(text);
        button.setFont(new Font("Arial", Font.BOLD, 14));
        button.setBackground(new Color(70, 130, 180));
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setPreferredSize(new Dimension(140, 40));

        // Ajouter l'icône si disponible
        try {
            ImageIcon icon = new ImageIcon(iconPath);
            Image scaledIcon = icon.getImage().getScaledInstance(20, 20, Image.SCALE_SMOOTH);
            button.setIcon(new ImageIcon(scaledIcon));
            button.setHorizontalTextPosition(SwingConstants.RIGHT);
            button.setIconTextGap(5);
        } catch (Exception e) {
            System.err.println("Erreur de chargement de l'icône: " + iconPath);
        }

        button.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                button.setBackground(new Color(30, 90, 140));
            }

            public void mouseExited(java.awt.event.MouseEvent evt) {
                button.setBackground(new Color(70, 130, 180));
            }
        });

        return button;
    }

    private void updateCartButton() {
        int itemCount = cart.getItemCount();
        cartButton.setText("Cart (" + itemCount + ")");
    }

    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }

        SwingUtilities.invokeLater(() -> {
            ToyStoreApp app = new ToyStoreApp();
            app.setVisible(true);
        });
    }
}