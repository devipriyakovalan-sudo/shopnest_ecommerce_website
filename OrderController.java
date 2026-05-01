package com.shopnest.controller;

import com.shopnest.dto.OrderRequest;
import com.shopnest.model.*;
import com.shopnest.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.*;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/orders")
@CrossOrigin(origins = "*")
public class OrderController {

    @Autowired private OrderRepository orderRepository;
    @Autowired private UserRepository userRepository;
    @Autowired private ProductRepository productRepository;

    // POST place order
    @PostMapping
    public ResponseEntity<?> placeOrder(@RequestBody OrderRequest req) {
        User user = userRepository.findById(req.getUserId())
            .orElseThrow(() -> new RuntimeException("User not found"));

        List<OrderItem> items = new ArrayList<>();
        double subtotal = 0;

        for (OrderRequest.CartItem ci : req.getItems()) {
            Product p = productRepository.findById(ci.getProductId())
                .orElseThrow(() -> new RuntimeException("Product not found: " + ci.getProductId()));
            double total = p.getPrice() * ci.getQuantity();
            subtotal += total;
            items.add(OrderItem.builder()
                .product(p).quantity(ci.getQuantity())
                .unitPrice(p.getPrice()).totalPrice(total).build());
        }

        double shipping = subtotal > 999 ? 0.0 : 99.0;

        Order order = Order.builder()
            .user(user).items(items)
            .totalAmount(subtotal + shipping)
            .shippingAmount(shipping)
            .shippingAddress(req.getShippingAddress())
            .paymentMethod(req.getPaymentMethod())
            .status(Order.OrderStatus.CONFIRMED)
            .build();

        items.forEach(i -> i.setOrder(order));
        Order saved = orderRepository.save(order);
        return ResponseEntity.ok(Map.of(
            "orderId", saved.getId(),
            "status", saved.getStatus(),
            "total", saved.getTotalAmount(),
            "message", "Order placed successfully! 🎉"
        ));
    }

    // GET orders by user
    @GetMapping("/user/{userId}")
    public ResponseEntity<?> getUserOrders(@PathVariable Long userId) {
        return ResponseEntity.ok(orderRepository.findByUserIdOrderByCreatedAtDesc(userId));
    }

    // GET single order
    @GetMapping("/{id}")
    public ResponseEntity<?> getOrder(@PathVariable Long id) {
        return orderRepository.findById(id)
            .map(ResponseEntity::ok)
            .orElse(ResponseEntity.notFound().build());
    }

    // PUT update order status (Admin)
    @PutMapping("/{id}/status")
    public ResponseEntity<?> updateStatus(@PathVariable Long id,
                                          @RequestParam Order.OrderStatus status) {
        return orderRepository.findById(id).map(o -> {
            o.setStatus(status);
            return ResponseEntity.ok(orderRepository.save(o));
        }).orElse(ResponseEntity.notFound().build());
    }
}
