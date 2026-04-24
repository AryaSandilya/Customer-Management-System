package com.amit.customer_management_system.service;

import com.amit.customer_management_system.entity.Customer;

public interface CustomerService {
    void deleteCustomer(String customer_id);
    void updateCustomer(String customer_id,String password);
    Customer findCustomer(Long customer_id);
    Customer saveCustomer(Customer customer);
}
