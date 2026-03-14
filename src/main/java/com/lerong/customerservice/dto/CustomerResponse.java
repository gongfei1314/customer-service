package com.lerong.customerservice.dto;

import com.lerong.customerservice.entity.Customer;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * Customer Response DTO
 * Used to send customer data to clients
 *
 * @author Claude Code
 * @version 1.0
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class CustomerResponse {
    private Long id;
    private String name;
    private String code;
    private String contact;
    private String phone;
    private String email;
    private String address;
    private Customer.CustomerType type;
    private Boolean status;
    private Customer.CustomerLevel level;
    private BigDecimal creditLimit;
    private String notes;
    private Long createdBy;
    private Long updatedBy;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
