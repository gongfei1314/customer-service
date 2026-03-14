package com.lerong.customerservice.dto;

import com.lerong.customerservice.entity.Customer;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import jakarta.validation.constraints.DecimalMin;
import lombok.Data;

import java.math.BigDecimal;

/**
 * Customer Create Request DTO
 * Used for creating new customers
 *
 * @author Claude Code
 * @version 1.0
 */
@Data
public class CustomerCreateRequest {

    @NotBlank(message = "Customer name is required")
    @Size(min = 2, max = 100, message = "Customer name must be between 2 and 100 characters")
    private String name;

    @NotBlank(message = "Customer code is required")
    @Size(min = 2, max = 50, message = "Customer code must be between 2 and 50 characters")
    private String code;

    @Size(max = 50, message = "Contact name must not exceed 50 characters")
    private String contact;

    @Size(max = 20, message = "Phone number must not exceed 20 characters")
    private String phone;

    @Email(message = "Email must be valid")
    @Size(max = 100, message = "Email must not exceed 100 characters")
    private String email;

    @Size(max = 200, message = "Address must not exceed 200 characters")
    private String address;

    private Customer.CustomerType type;

    private Customer.CustomerLevel level;

    @DecimalMin(value = "0.0", message = "Credit limit must be positive")
    private BigDecimal creditLimit;

    private String notes;
}
