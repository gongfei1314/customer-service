package com.lerong.customerservice.repository;

import com.lerong.customerservice.entity.Customer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Customer Repository
 * Data access layer for Customer entity
 *
 * @author Claude Code
 * @version 1.0
 */
@Repository
public interface CustomerRepository extends JpaRepository<Customer, Long>, JpaSpecificationExecutor<Customer> {

    /**
     * Find customer by name
     */
    Optional<Customer> findByName(String name);

    /**
     * Find customer by code
     */
    Optional<Customer> findByCode(String code);

    /**
     * Check if name exists
     */
    boolean existsByName(String name);

    /**
     * Check if code exists
     */
    boolean existsByCode(String code);

    /**
     * Find customers by type
     */
    List<Customer> findByType(Customer.CustomerType type);

    /**
     * Find customers by status
     */
    List<Customer> findByStatus(Boolean status);

    /**
     * Find customers by level
     */
    List<Customer> findByLevel(Customer.CustomerLevel level);

    /**
     * Find active customers by type
     */
    List<Customer> findByTypeAndStatus(Customer.CustomerType type, Boolean status);

    /**
     * Search customers by name, code, contact, or phone containing the keyword
     */
    @Query("SELECT c FROM Customer c WHERE c.name LIKE %:keyword% OR c.code LIKE %:keyword% OR c.contact LIKE %:keyword% OR c.phone LIKE %:keyword% OR c.email LIKE %:keyword%")
    List<Customer> searchCustomers(@Param("keyword") String keyword);

    /**
     * Count customers by type
     */
    long countByType(Customer.CustomerType type);

    /**
     * Count customers by level
     */
    long countByLevel(Customer.CustomerLevel level);

    /**
     * Count active customers
     */
    long countByStatusTrue();
}
