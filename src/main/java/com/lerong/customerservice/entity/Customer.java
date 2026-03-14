package com.lerong.customerservice.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * Customer Entity
 * Represents a customer in the system
 *
 * @author Claude Code
 * @version 1.0
 */
@Entity
@Table(name = "customers", indexes = {
    @Index(name = "idx_customer_name", columnList = "name"),
    @Index(name = "idx_customer_code", columnList = "code"),
    @Index(name = "idx_customer_type", columnList = "type"),
    @Index(name = "idx_customer_status", columnList = "status"),
    @Index(name = "idx_customer_level", columnList = "level")
})
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Customer {

    public enum CustomerType {
        POTENTIAL,
        ACTIVE,
        INACTIVE
    }

    public enum CustomerLevel {
        A,
        B,
        C
    }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Customer name is required")
    @Size(min = 2, max = 100, message = "Customer name must be between 2 and 100 characters")
    @Column(unique = true, nullable = false, length = 100)
    private String name;

    @NotBlank(message = "Customer code is required")
    @Size(min = 2, max = 50, message = "Customer code must be between 2 and 50 characters")
    @Column(unique = true, nullable = false, length = 50)
    private String code;

    @Size(max = 50, message = "Contact name must not exceed 50 characters")
    @Column(length = 50)
    private String contact;

    @Size(max = 20, message = "Phone number must not exceed 20 characters")
    @Column(length = 20)
    private String phone;

    @Email(message = "Email must be valid")
    @Size(max = 100, message = "Email must not exceed 100 characters")
    @Column(length = 100)
    private String email;

    @Size(max = 200, message = "Address must not exceed 200 characters")
    @Column(length = 200)
    private String address;

    @Enumerated(EnumType.STRING)
    @Column(length = 20, nullable = false)
    private CustomerType type = CustomerType.POTENTIAL;

    @Column(nullable = false)
    private Boolean status = true;

    @Enumerated(EnumType.STRING)
    @Column(length = 5)
    private CustomerLevel level;

    @Column(precision = 15, scale = 2)
    private BigDecimal creditLimit;

    @Column(columnDefinition = "TEXT")
    private String notes;

    @Column(name = "created_by")
    private Long createdBy;

    @Column(name = "updated_by")
    private Long updatedBy;

    @CreationTimestamp
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @UpdateTimestamp
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
        updatedAt = LocalDateTime.now();
    }

    @PreUpdate
    protected void onUpdate() {
        updatedAt = LocalDateTime.now();
    }
}
