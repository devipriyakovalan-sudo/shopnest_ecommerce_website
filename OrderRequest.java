package com.shopnest.dto;
import lombok.Data;
import java.util.List;

@Data
public class OrderRequest {
    private Long userId;
    private List<CartItem> items;
    private String shippingAddress;
    private String paymentMethod;

    @Data
    public static class CartItem {
        private Long productId;
        private Integer quantity;
    }
}
