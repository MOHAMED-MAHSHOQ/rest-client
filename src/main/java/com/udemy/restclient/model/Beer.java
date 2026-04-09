package com.udemy.restclient.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "beer")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Beer {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @NotBlank(message = "Beer name cannot be blank")
    @Size(min = 1, max = 100, message = "Beer name must be between 1 and 100 characters")
    @Column(name = "name", nullable = false, length = 100)
    private String name;

    @Enumerated(EnumType.STRING)
    @Column(name = "style", nullable = false)
    private BeerStyle style;

    @NotBlank(message = "UPC cannot be blank")
    @Column(name = "upc", nullable = false, length = 25, unique = true)
    private String upc;

    @Min(value = 0, message = "Quantity on hand cannot be negative")
    @Column(name = "quantity_on_hand")
    private Integer quantityOnHand;

    @NotNull(message = "Price cannot be null")
    @DecimalMin(value = "0.01", message = "Price must be at least 0.01")
    @Column(name = "price", nullable = false, precision = 10, scale = 2)
    private BigDecimal price;

    @Column(name = "created_date", updatable = false)
    private LocalDateTime createdDate;

    @Column(name = "last_modified_date")
    private LocalDateTime lastModifiedDate;

    @PrePersist
    protected void onCreate() {
        createdDate = LocalDateTime.now();
        lastModifiedDate = LocalDateTime.now();
    }

    @PreUpdate
    protected void onUpdate() {
        lastModifiedDate = LocalDateTime.now();
    }

    public enum BeerStyle {
        LAGER,
        PILSNER,
        STOUT,
        GOSE,
        PORTER,
        ALE,
        WHEAT,
        IPA,
        PALE_ALE,
        SAISON
    }
}
