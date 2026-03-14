package com.lerong.customerservice.service;

import com.lerong.customerservice.entity.Customer;
import com.lerong.customerservice.exception.ResourceNotFoundException;
import com.lerong.customerservice.repository.CustomerRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

/**
 * Customer Service
 * Business logic for customer management
 *
 * @author Claude Code
 * @version 1.0
 */
@Service
@RequiredArgsConstructor
@Slf4j
@Transactional
public class CustomerService {

    private final CustomerRepository customerRepository;

    /**
     * Create a new customer
     */
    public Customer createCustomer(Customer customer) {
        log.info("Creating new customer: {}", customer.getName());

        // Check if name already exists
        if (customerRepository.existsByName(customer.getName())) {
            throw new IllegalArgumentException("Customer name already exists: " + customer.getName());
        }

        // Check if code already exists
        if (customerRepository.existsByCode(customer.getCode())) {
            throw new IllegalArgumentException("Customer code already exists: " + customer.getCode());
        }

        // Set default values
        if (customer.getType() == null) {
            customer.setType(Customer.CustomerType.POTENTIAL);
        }
        if (customer.getStatus() == null) {
            customer.setStatus(true);
        }

        Customer savedCustomer = customerRepository.save(customer);
        log.info("Customer created successfully with ID: {}", savedCustomer.getId());
        return savedCustomer;
    }

    /**
     * Get customer by ID
     */
    @Transactional(readOnly = true)
    public Optional<Customer> getCustomerById(Long id) {
        log.info("Fetching customer by ID: {}", id);
        return customerRepository.findById(id);
    }

    /**
     * Get customer by code
     */
    @Transactional(readOnly = true)
    public Optional<Customer> getCustomerByCode(String code) {
        log.info("Fetching customer by code: {}", code);
        return customerRepository.findByCode(code);
    }

    /**
     * Get all customers with pagination
     */
    @Transactional(readOnly = true)
    public Page<Customer> getAllCustomers(Pageable pageable) {
        log.info("Fetching all customers with pagination");
        return customerRepository.findAll(pageable);
    }

    /**
     * Get all customers without pagination
     */
    @Transactional(readOnly = true)
    public List<Customer> getAllCustomers() {
        log.info("Fetching all customers");
        return customerRepository.findAll();
    }

    /**
     * Get customers by type
     */
    @Transactional(readOnly = true)
    public List<Customer> getCustomersByType(Customer.CustomerType type) {
        log.info("Fetching customers by type: {}", type);
        return customerRepository.findByType(type);
    }

    /**
     * Get customers by status
     */
    @Transactional(readOnly = true)
    public List<Customer> getCustomersByStatus(Boolean status) {
        log.info("Fetching customers by status: {}", status);
        return customerRepository.findByStatus(status);
    }

    /**
     * Get customers by level
     */
    @Transactional(readOnly = true)
    public List<Customer> getCustomersByLevel(Customer.CustomerLevel level) {
        log.info("Fetching customers by level: {}", level);
        return customerRepository.findByLevel(level);
    }

    /**
     * Search customers by keyword
     */
    @Transactional(readOnly = true)
    public List<Customer> searchCustomers(String keyword) {
        log.info("Searching customers with keyword: {}", keyword);
        return customerRepository.searchCustomers(keyword);
    }

    /**
     * Update customer
     */
    public Customer updateCustomer(Long id, Customer customerDetails) {
        log.info("Updating customer with ID: {}", id);

        Customer customer = customerRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Customer", id));

        // Update fields if provided
        if (customerDetails.getName() != null && !customerDetails.getName().equals(customer.getName())) {
            // Check if new name already exists
            if (customerRepository.existsByName(customerDetails.getName())) {
                throw new IllegalArgumentException("Customer name already exists: " + customerDetails.getName());
            }
            customer.setName(customerDetails.getName());
        }

        if (customerDetails.getCode() != null && !customerDetails.getCode().equals(customer.getCode())) {
            // Check if new code already exists
            if (customerRepository.existsByCode(customerDetails.getCode())) {
                throw new IllegalArgumentException("Customer code already exists: " + customerDetails.getCode());
            }
            customer.setCode(customerDetails.getCode());
        }

        if (customerDetails.getContact() != null) {
            customer.setContact(customerDetails.getContact());
        }

        if (customerDetails.getPhone() != null) {
            customer.setPhone(customerDetails.getPhone());
        }

        if (customerDetails.getEmail() != null) {
            customer.setEmail(customerDetails.getEmail());
        }

        if (customerDetails.getAddress() != null) {
            customer.setAddress(customerDetails.getAddress());
        }

        if (customerDetails.getType() != null) {
            customer.setType(customerDetails.getType());
        }

        if (customerDetails.getLevel() != null) {
            customer.setLevel(customerDetails.getLevel());
        }

        if (customerDetails.getCreditLimit() != null) {
            customer.setCreditLimit(customerDetails.getCreditLimit());
        }

        if (customerDetails.getNotes() != null) {
            customer.setNotes(customerDetails.getNotes());
        }

        Customer updatedCustomer = customerRepository.save(customer);
        log.info("Customer updated successfully: {}", updatedCustomer.getId());
        return updatedCustomer;
    }

    /**
     * Delete customer
     */
    public void deleteCustomer(Long id) {
        log.info("Deleting customer with ID: {}", id);

        if (!customerRepository.existsById(id)) {
            throw new ResourceNotFoundException("Customer", id);
        }

        customerRepository.deleteById(id);
        log.info("Customer deleted successfully: {}", id);
    }

    /**
     * Toggle customer status
     */
    public void toggleCustomerStatus(Long id) {
        log.info("Toggling status for customer ID: {}", id);

        Customer customer = customerRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Customer", id));

        customer.setStatus(!customer.getStatus());
        customerRepository.save(customer);

        log.info("Customer status toggled successfully: {}, new status: {}", id, customer.getStatus());
    }

    /**
     * Count customers by type
     */
    @Transactional(readOnly = true)
    public long countByType(Customer.CustomerType type) {
        return customerRepository.countByType(type);
    }

    /**
     * Count customers by level
     */
    @Transactional(readOnly = true)
    public long countByLevel(Customer.CustomerLevel level) {
        return customerRepository.countByLevel(level);
    }

    /**
     * Count active customers
     */
    @Transactional(readOnly = true)
    public long countActiveCustomers() {
        return customerRepository.countByStatusTrue();
    }

    /**
     * Check if name exists
     */
    @Transactional(readOnly = true)
    public boolean existsByName(String name) {
        return customerRepository.existsByName(name);
    }

    /**
     * Check if code exists
     */
    @Transactional(readOnly = true)
    public boolean existsByCode(String code) {
        return customerRepository.existsByCode(code);
    }
}
