package com.toystore.ui;

import com.toystore.models.ShoppingCart;
import com.toystore.models.Toy;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class ToysPanel extends JPanel {
    private ShoppingCart cart;
    private List<Toy> allToys;
    private JPanel toysGridPanel;
    private JComboBox<String> categoryFilter;
    private Runnable cartUpdateCallback;

    public ToysPanel(ShoppingCart cart) {
        this.cart = cart;
        this.allToys = initializeToys();

        setLayout(new BorderLayout(10, 10));
        setBackground(new Color(255, 250, 240));

        JPanel topPanel = createTopPanel();
        add(topPanel, BorderLayout.NORTH);

        toysGridPanel = new JPanel(new GridLayout(0, 3, 15, 15));
        toysGridPanel.setBackground(new Color(255, 250, 240));
        toysGridPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        displayToys(allToys);

        JScrollPane scrollPane = new JScrollPane(toysGridPanel);
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
        scrollPane.getVerticalScrollBar().setUnitIncrement(16);
        add(scrollPane, BorderLayout.CENTER);
    }

    public void setCartUpdateCallback(Runnable callback) {
        this.cartUpdateCallback = callback;
    }

    private JPanel createTopPanel() {
        JPanel topPanel = new JPanel(new BorderLayout(10, 10));
        topPanel.setBackground(new Color(255, 250, 240));
        topPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JLabel titleLabel = new JLabel("Our Toy Collection");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 28));
        titleLabel.setForeground(new Color(255, 105, 180));
        topPanel.add(titleLabel, BorderLayout.WEST);

        JPanel filterPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        filterPanel.setOpaque(false);

        JLabel filterLabel = new JLabel("Filter by Category:");
        filterLabel.setFont(new Font("Arial", Font.PLAIN, 14));

        String[] categories = {"All", "Action Figures", "Educational", "Dolls", "Vehicles", "Board Games"};
        categoryFilter = new JComboBox<>(categories);
        categoryFilter.setFont(new Font("Arial", Font.PLAIN, 14));
        categoryFilter.addActionListener(e -> filterToys());

        filterPanel.add(filterLabel);
        filterPanel.add(categoryFilter);

        topPanel.add(filterPanel, BorderLayout.EAST);

        return topPanel;
    }

    private void filterToys() {
        String selectedCategory = (String) categoryFilter.getSelectedItem();
        if ("All".equals(selectedCategory)) {
            displayToys(allToys);
        } else {
            List<Toy> filteredToys = new ArrayList<>();
            for (Toy toy : allToys) {
                if (toy.getCategory().equals(selectedCategory)) {
                    filteredToys.add(toy);
                }
            }
            displayToys(filteredToys);
        }
    }

    private void displayToys(List<Toy> toys) {
        toysGridPanel.removeAll();

        for (Toy toy : toys) {
            JPanel toyCard = createToyCard(toy);
            toysGridPanel.add(toyCard);
        }

        toysGridPanel.revalidate();
        toysGridPanel.repaint();
    }

    private JPanel createToyCard(Toy toy) {
        JPanel card = new JPanel();
        card.setLayout(new BorderLayout(5, 5));
        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(200, 200, 200), 1),
                BorderFactory.createEmptyBorder(10, 10, 10, 10)
        ));

        // Image du jouet
        JLabel imageLabel = new JLabel();
        imageLabel.setHorizontalAlignment(JLabel.CENTER);
        imageLabel.setPreferredSize(new Dimension(150, 150));
        imageLabel.setBorder(BorderFactory.createLineBorder(new Color(230, 230, 230), 1));
        imageLabel.setOpaque(true);
        imageLabel.setBackground(new Color(248, 248, 255));

        try {
            // Méthode 1: Utiliser getResource pour charger depuis le classpath
            java.net.URL imageUrl = getClass().getResource("/" + toy.getImagePath());
            
            if (imageUrl != null) {
                ImageIcon icon = new ImageIcon(imageUrl);
                Image scaledImage = icon.getImage().getScaledInstance(120, 120, Image.SCALE_SMOOTH);
                imageLabel.setIcon(new ImageIcon(scaledImage));
            } else {
                // Méthode 2: Si la méthode 1 échoue, essayer le chemin direct
                ImageIcon icon = new ImageIcon(toy.getImagePath());
                if (icon.getImageLoadStatus() == java.awt.MediaTracker.COMPLETE) {
                    Image scaledImage = icon.getImage().getScaledInstance(120, 120, Image.SCALE_SMOOTH);
                    imageLabel.setIcon(new ImageIcon(scaledImage));
                } else {
                    throw new Exception("Image introuvable");
                }
            }
        } catch (Exception e) {
            imageLabel.setText("Image non disponible");
            imageLabel.setFont(new Font("Arial", Font.PLAIN, 12));
            System.err.println("Erreur de chargement: " + toy.getImagePath());
            System.err.println("Répertoire de travail: " + System.getProperty("user.dir"));
        }

        card.add(imageLabel, BorderLayout.NORTH);

        JPanel infoPanel = new JPanel(new GridLayout(3, 1, 5, 5));
        infoPanel.setOpaque(false);

        JLabel nameLabel = new JLabel(toy.getName());
        nameLabel.setFont(new Font("Arial", Font.BOLD, 14));
        nameLabel.setHorizontalAlignment(JLabel.CENTER);
        nameLabel.setForeground(new Color(50, 50, 50));

        JLabel priceLabel = new JLabel("دج" + String.format("%.2f", toy.getPrice()));
        priceLabel.setFont(new Font("Arial", Font.BOLD, 16));
        priceLabel.setHorizontalAlignment(JLabel.CENTER);
        priceLabel.setForeground(new Color(0, 128, 0));

        JButton addButton = new JButton("Add to Cart");
        addButton.setFont(new Font("Arial", Font.BOLD, 12));

        addButton.addActionListener(e -> {
            cart.addToy(toy);
            JOptionPane.showMessageDialog(this,
                    toy.getName() + " added to cart!",
                    "Success",
                    JOptionPane.INFORMATION_MESSAGE);
            if (cartUpdateCallback != null) {
                cartUpdateCallback.run();
            }
        });

        infoPanel.add(nameLabel);
        infoPanel.add(priceLabel);
        infoPanel.add(addButton);

        card.add(infoPanel, BorderLayout.CENTER);

        return card;
    }

    private List<Toy> initializeToys() {
        List<Toy> toys = new ArrayList<>();

        toys.add(new Toy("Super Hero Figure", 1000, "Action Figures", "resources/icons/hero.png"));
        toys.add(new Toy("Robot Warrior", 2000, "Action Figures", "resources/icons/robot.png"));
        toys.add(new Toy("Space Explorer", 2000, "Action Figures", "resources/icons/space.png"));

        toys.add(new Toy("Math Puzzle Set", 1500, "Educational", "resources/icons/math.png"));
        toys.add(new Toy("Science Kit", 2999, "Educational", "resources/icons/science.png"));
        toys.add(new Toy("Building Blocks", 1899, "Educational", "resources/icons/blocks.png"));

        toys.add(new Toy("Princess Doll", 2599, "Dolls", "resources/icons/princess.png"));
        toys.add(new Toy("Baby Doll", 1, "Dolls", "resources/icons/baby.png"));
        toys.add(new Toy("Fashion Doll", 2799, "Dolls", "resources/icons/fashion.png"));

        toys.add(new Toy("Race Car", 1699, "Vehicles", "resources/icons/car.png"));
        toys.add(new Toy("Fire Truck", 2399, "Vehicles", "resources/icons/truck.png"));
        toys.add(new Toy("Monster Truck", 1999, "Vehicles", "resources/icons/monster.png"));

        toys.add(new Toy("Chess Set", 3299, "Board Games", "resources/icons/chess.png"));
        toys.add(new Toy("Puzzle Game", 1499, "Board Games", "resources/icons/puzzle.png"));
        toys.add(new Toy("Strategy Game", 28009, "Board Games", "resources/icons/strat.png"));

        return toys;
    }
}