package com.shopnest.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;

@Entity
@Table(name = "products")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Product name is required")
    @Column(nullable = false)
    private String name;

    @NotBlank(message = "Category is required")
    private String category;

    @Column(columnDefinition = "TEXT")
    private String description;

    @NotNull
    @DecimalMin(value = "0.0", inclusive = false)
    private Double price;

    private Double oldPrice;

    @Min(0)
    private Integer stock;

    private Double rating;

    private Integer reviews;

    private String imageUrl;

    private String badge;      // SALE, NEW etc.

    private Boolean isNew;

    @Column(nullable = false)
    private Boolean active = true;
}
