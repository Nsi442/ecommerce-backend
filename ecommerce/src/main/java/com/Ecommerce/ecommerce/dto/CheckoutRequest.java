package com.Ecommerce.ecommerce.dto;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

import java.util.List;

public class CheckoutRequest {
    @NotEmpty
    private List<CartItem> items;

    public static class CartItem {
        @NotNull
        private Long productId;

        @NotNull
        private Integer quantity;

        // Constructors
        public CartItem() {}

        public CartItem(Long productId, Integer quantity) {
            this.productId = productId;
            this.quantity = quantity;
        }

        // Getters and Setters
        public Long getProductId() { return productId; }
        public void setProductId(Long productId) { this.productId = productId; }

        public Integer getQuantity() { return quantity; }
        public void setQuantity(Integer quantity) { this.quantity = quantity; }
    }

    // Constructors
    public CheckoutRequest() {}

    public CheckoutRequest(List<CartItem> items) {
        this.items = items;
    }

    // Getters and Setters
    public List<CartItem> getItems() { return items; }
    public void setItems(List<CartItem> items) { this.items = items; }
}