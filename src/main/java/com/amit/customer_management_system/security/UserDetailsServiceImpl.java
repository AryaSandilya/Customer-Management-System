//package com.amit.customer_management_system.security;
//
//import com.amit.customer_management_system.entity.Customer;
//import com.amit.customer_management_system.repository.CustomerRepository;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.security.core.userdetails.UserDetails;
//import org.springframework.security.core.userdetails.UserDetailsService;
//import org.springframework.security.core.userdetails.UsernameNotFoundException;
//import org.springframework.stereotype.Service;
//
//@Service
//public class UserDetailsServiceImpl implements UserDetailsService {
//    private final CustomerRepository customerRepository;
//
//    @Autowired
//    UserDetailsServiceImpl(CustomerRepository customerRepository) {
//        this.customerRepository = customerRepository;
//    }
//
//    @Override
//    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
////        Customer customer = (Customer) customerRepository.findByEmail(username);
////        return new UserPrinciple(customer);
//        return null;
//    }
//}
