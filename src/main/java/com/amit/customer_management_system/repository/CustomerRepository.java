package com.amit.customer_management_system.repository;

import com.amit.customer_management_system.entity.Customer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.security.core.userdetails.UserDetails;

public interface CustomerRepository extends JpaRepository<Customer, Long> {

    UserDetails findByEmail(String email);
}
