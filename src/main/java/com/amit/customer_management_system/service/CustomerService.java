package com.amit.customer_management_system.service;

import com.amit.customer_management_system.entity.Customer;

public interface CustomerService {
    void deleteCustomer(String customer_id);
    Customer updateCustomer(Customer customer);
    Customer findCustomer(Long customer_id);
    Customer saveCustomer(Customer customer);
}
