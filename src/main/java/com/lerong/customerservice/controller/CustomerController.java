package com.lerong.customerservice.controller;

import com.lerong.customerservice.dto.CustomerCreateRequest;
import com.lerong.customerservice.dto.CustomerResponse;
import com.lerong.customerservice.dto.CustomerUpdateRequest;
import com.lerong.customerservice.entity.Customer;
import com.lerong.customerservice.service.CustomerService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * Customer Controller
 * Full CRUD customer management APIs
 *
 * @author Claude Code
 * @version 1.0
 */
@RestController
@RequestMapping("/api/customers")
@RequiredArgsConstructor
@Slf4j
public class CustomerController {

    private final CustomerService customerService;

    /**
     * Health check endpoint
     */
    @GetMapping("/health")
    public ResponseEntity<Map<String, Object>> health() {
        Map<String, Object> response = new HashMap<>();
        response.put("status", "UP");
        response.put("service", "customer-service");
        response.put("timestamp", System.currentTimeMillis());
        return ResponseEntity.ok(response);
    }

    /**
     * Create a new customer
     */
    @PostMapping
    public ResponseEntity<CustomerResponse> createCustomer(@Valid @RequestBody CustomerCreateRequest request) {
        log.info("Creating customer: {}", request.getName());

        Customer customer = convertToEntity(request);
        Customer createdCustomer = customerService.createCustomer(customer);

        return new ResponseEntity<>(convertToResponse(createdCustomer), HttpStatus.CREATED);
    }

    /**
     * Get customer by ID
     */
    @GetMapping("/{id}")
    public ResponseEntity<CustomerResponse> getCustomerById(@PathVariable Long id) {
        log.info("Fetching customer by ID: {}", id);

        Customer customer = customerService.getCustomerById(id)
                .orElseThrow(() -> new com.lerong.customerservice.exception.ResourceNotFoundException("Customer", id));

        return ResponseEntity.ok(convertToResponse(customer));
    }

    /**
     * Get customer by code
     */
    @GetMapping("/code/{code}")
    public ResponseEntity<CustomerResponse> getCustomerByCode(@PathVariable String code) {
        log.info("Fetching customer by code: {}", code);

        Customer customer = customerService.getCustomerByCode(code)
                .orElseThrow(() -> new com.lerong.customerservice.exception.ResourceNotFoundException("Customer", "code", code));

        return ResponseEntity.ok(convertToResponse(customer));
    }

    /**
     * Get all customers with pagination
     */
    @GetMapping
    public ResponseEntity<Page<CustomerResponse>> getAllCustomers(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "id") String sortBy,
            @RequestParam(defaultValue = "asc") String sortDir) {

        log.info("Fetching all customers with pagination - page: {}, size: {}", page, size);

        Sort sort = sortDir.equalsIgnoreCase("asc") ? Sort.by(sortBy).ascending() : Sort.by(sortBy).descending();
        Pageable pageable = PageRequest.of(page, size, sort);

        Page<Customer> customers = customerService.getAllCustomers(pageable);
        Page<CustomerResponse> responses = customers.map(this::convertToResponse);

        return ResponseEntity.ok(responses);
    }

    /**
     * Get all customers without pagination
     */
    @GetMapping("/all")
    public ResponseEntity<List<CustomerResponse>> getAllCustomersList() {
        log.info("Fetching all customers");

        List<Customer> customers = customerService.getAllCustomers();
        List<CustomerResponse> responses = customers.stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());

        return ResponseEntity.ok(responses);
    }

    /**
     * Get customers by type
     */
    @GetMapping("/type/{type}")
    public ResponseEntity<List<CustomerResponse>> getCustomersByType(@PathVariable String type) {
        log.info("Fetching customers by type: {}", type);

        Customer.CustomerType customerType = Customer.CustomerType.valueOf(type.toUpperCase());
        List<Customer> customers = customerService.getCustomersByType(customerType);
        List<CustomerResponse> responses = customers.stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());

        return ResponseEntity.ok(responses);
    }

    /**
     * Get customers by status
     */
    @GetMapping("/status/{status}")
    public ResponseEntity<List<CustomerResponse>> getCustomersByStatus(@PathVariable Boolean status) {
        log.info("Fetching customers by status: {}", status);

        List<Customer> customers = customerService.getCustomersByStatus(status);
        List<CustomerResponse> responses = customers.stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());

        return ResponseEntity.ok(responses);
    }

    /**
     * Get customers by level
     */
    @GetMapping("/level/{level}")
    public ResponseEntity<List<CustomerResponse>> getCustomersByLevel(@PathVariable String level) {
        log.info("Fetching customers by level: {}", level);

        Customer.CustomerLevel customerLevel = Customer.CustomerLevel.valueOf(level.toUpperCase());
        List<Customer> customers = customerService.getCustomersByLevel(customerLevel);
        List<CustomerResponse> responses = customers.stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());

        return ResponseEntity.ok(responses);
    }

    /**
     * Search customers by keyword
     */
    @GetMapping("/search")
    public ResponseEntity<List<CustomerResponse>> searchCustomers(@RequestParam String keyword) {
        log.info("Searching customers with keyword: {}", keyword);

        List<Customer> customers = customerService.searchCustomers(keyword);
        List<CustomerResponse> responses = customers.stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());

        return ResponseEntity.ok(responses);
    }

    /**
     * Update customer
     */
    @PutMapping("/{id}")
    public ResponseEntity<CustomerResponse> updateCustomer(
            @PathVariable Long id,
            @Valid @RequestBody CustomerUpdateRequest request) {

        log.info("Updating customer with ID: {}", id);

        Customer customerDetails = convertToEntity(request);
        Customer updatedCustomer = customerService.updateCustomer(id, customerDetails);

        return ResponseEntity.ok(convertToResponse(updatedCustomer));
    }

    /**
     * Delete customer
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, String>> deleteCustomer(@PathVariable Long id) {
        log.info("Deleting customer with ID: {}", id);

        customerService.deleteCustomer(id);

        Map<String, String> response = new HashMap<>();
        response.put("message", "Customer deleted successfully");
        response.put("deletedCustomerId", id.toString());

        return ResponseEntity.ok(response);
    }

    /**
     * Toggle customer status
     */
    @PatchMapping("/{id}/status")
    public ResponseEntity<CustomerResponse> toggleCustomerStatus(@PathVariable Long id) {
        log.info("Toggling status for customer ID: {}", id);

        customerService.toggleCustomerStatus(id);

        Customer customer = customerService.getCustomerById(id)
                .orElseThrow(() -> new com.lerong.customerservice.exception.ResourceNotFoundException("Customer", id));

        return ResponseEntity.ok(convertToResponse(customer));
    }

    /**
     * Get statistics
     */
    @GetMapping("/stats/summary")
    public ResponseEntity<Map<String, Object>> getStatistics() {
        log.info("Fetching customer statistics");

        Map<String, Object> stats = new HashMap<>();
        stats.put("totalCustomers", customerService.getAllCustomers().size());
        stats.put("activeCustomers", customerService.countActiveCustomers());
        stats.put("potentialCustomers", customerService.countByType(Customer.CustomerType.POTENTIAL));
        stats.put("activeTypeCustomers", customerService.countByType(Customer.CustomerType.ACTIVE));
        stats.put("inactiveCustomers", customerService.countByType(Customer.CustomerType.INACTIVE));
        stats.put("levelACustomers", customerService.countByLevel(Customer.CustomerLevel.A));
        stats.put("levelBCustomers", customerService.countByLevel(Customer.CustomerLevel.B));
        stats.put("levelCCustomers", customerService.countByLevel(Customer.CustomerLevel.C));

        return ResponseEntity.ok(stats);
    }

    // Helper methods to convert between Entity and DTO

    private CustomerResponse convertToResponse(Customer customer) {
        return new CustomerResponse(
                customer.getId(),
                customer.getName(),
                customer.getCode(),
                customer.getContact(),
                customer.getPhone(),
                customer.getEmail(),
                customer.getAddress(),
                customer.getType(),
                customer.getStatus(),
                customer.getLevel(),
                customer.getCreditLimit(),
                customer.getNotes(),
                customer.getCreatedBy(),
                customer.getUpdatedBy(),
                customer.getCreatedAt(),
                customer.getUpdatedAt()
        );
    }

    private Customer convertToEntity(CustomerCreateRequest request) {
        Customer customer = new Customer();
        customer.setName(request.getName());
        customer.setCode(request.getCode());
        customer.setContact(request.getContact());
        customer.setPhone(request.getPhone());
        customer.setEmail(request.getEmail());
        customer.setAddress(request.getAddress());
        customer.setType(request.getType());
        customer.setLevel(request.getLevel());
        customer.setCreditLimit(request.getCreditLimit());
        customer.setNotes(request.getNotes());
        return customer;
    }

    private Customer convertToEntity(CustomerUpdateRequest request) {
        Customer customer = new Customer();
        customer.setName(request.getName());
        customer.setCode(request.getCode());
        customer.setContact(request.getContact());
        customer.setPhone(request.getPhone());
        customer.setEmail(request.getEmail());
        customer.setAddress(request.getAddress());
        customer.setType(request.getType());
        customer.setLevel(request.getLevel());
        customer.setCreditLimit(request.getCreditLimit());
        customer.setNotes(request.getNotes());
        return customer;
    }
}
