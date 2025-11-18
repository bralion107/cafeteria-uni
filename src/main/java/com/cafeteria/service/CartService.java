package com.cafeteria.service;

import com.cafeteria.model.CartItem;
import com.cafeteria.model.Product;
import com.cafeteria.repo.ProductRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.context.annotation.SessionScope;

import java.math.BigDecimal;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;

@Service
@SessionScope
public class CartService {

    private final ProductRepository productRepository;
    private final Map<Long, CartItem> items = new LinkedHashMap<>();

    public CartService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public void add(Long productId) {
        Product p = productRepository.findById(productId)
                .orElseThrow(() -> new IllegalArgumentException("Producto no encontrado: " + productId));

        CartItem item = items.get(productId);
        if (item == null) {
            item = new CartItem(p.getId(), p.getName(), p.getImage(), p.getPrice(), 1);
            items.put(productId, item);
        } else {
            item.setQuantity(item.getQuantity() + 1);
        }
    }

    public void remove(Long productId) {
        items.remove(productId);
    }

    public void clear() {
        items.clear();
    }

    public Collection<CartItem> getItems() {
        return items.values();
    }

    public BigDecimal getTotal() {
        return items.values().stream()
                .map(CartItem::getSubtotal)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    public boolean isEmpty() {
        return items.isEmpty();
    }
}
