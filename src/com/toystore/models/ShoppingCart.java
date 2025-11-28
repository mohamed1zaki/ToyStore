package com.toystore.models;

import java.util.ArrayList;
import java.util.List;

public class ShoppingCart {
    private List<CartItem> items;

    public ShoppingCart() {
        this.items = new ArrayList<>();
    }

    public void addToy(Toy toy) {
        for (CartItem item : items) {
            if (item.getToy().getName().equals(toy.getName())) {
                item.incrementQuantity();
                return;
            }
        }
        items.add(new CartItem(toy, 1));
    }

    public void removeToy(Toy toy) {
        items.removeIf(item -> item.getToy().getName().equals(toy.getName()));
    }

    public List<CartItem> getItems() {
        return new ArrayList<>(items);
    }

    public double getTotal() {
        return items.stream()
                   .mapToDouble(CartItem::getSubtotal)
                   .sum();
    }

    public void clear() {
        items.clear();
    }

    public int getItemCount() {
        return items.stream()
                   .mapToInt(CartItem::getQuantity)
                   .sum();
    }
}
