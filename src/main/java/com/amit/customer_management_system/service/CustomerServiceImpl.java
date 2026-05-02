package com.amit.customer_management_system.service;

import com.amit.customer_management_system.entity.Customer;
import com.amit.customer_management_system.repository.CustomerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CustomerServiceImpl implements CustomerService {

    private final CustomerRepository customerRepository;

    @Autowired
    CustomerServiceImpl(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    @Override
    public void deleteCustomer(String customer_id) {

    }
    @Override
    public Customer updateCustomer(Customer customer) {

        Customer existingCustomer =  customerRepository.getById(customer.getId());
        existingCustomer.setCustomerName(customer.getCustomerName());
        existingCustomer.setEmail(customer.getEmail());
        existingCustomer.setPassword(customer.getPassword());
        return customerRepository.save(existingCustomer);
    }

    @Override
    public Customer findCustomer(Long customer_id) {
        Customer customer = new Customer();
        customer = this.customerRepository.findById(customer_id).get();
        return customer;
    }

    @Override
    public Customer saveCustomer(Customer customer) {
        Customer savedCustomer = customerRepository.save(customer);
        return  savedCustomer;
    }

}
