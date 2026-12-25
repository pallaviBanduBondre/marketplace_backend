package com.web.ecommerce_backend.product.entity;

import com.web.ecommerce_backend.product.enums.ProductStatus;
import com.web.ecommerce_backend.user.entity.User;
import com.web.ecommerce_backend.user.enums.Role;
import jakarta.persistence.*;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.Instant;

@Entity
@Table( name = "products")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ProductEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Product name is required")
    @Column(nullable = false, length = 150)
    private String name;

    @Column(columnDefinition = "Text")
    private String description;

    @NotNull(message = "Product price is required")
    @DecimalMin(value = "0.01", message = "Price must be greater than zero")
    @Column(nullable = false, precision = 12,scale = 2)
    private BigDecimal price;

    @NotNull(message = "Stock quantity is required")
    @Min(value = 0, message = "Stock cannot be negative")
    @Column(nullable = false)
    private Integer stockQuantity;

    @Enumerated(EnumType.STRING)
    @Column( nullable = false)
    private ProductStatus status;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn (name = "seller_id", nullable = false)
    private  User seller;

   @Column(nullable = false, updatable = false)
    private Instant createdAt;

   @Column(nullable = false)
   private Instant updatedAt;

   @PrePersist
    public void prePersist(){
       Instant now = Instant.now();
       createdAt = now;
       updatedAt = now;
   }

   @PreUpdate
   public void preUpdate(){
   updatedAt = Instant.now();
   }
   }

