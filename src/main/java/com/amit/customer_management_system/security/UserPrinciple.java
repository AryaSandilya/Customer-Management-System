//package com.amit.customer_management_system.security;
//import com.amit.customer_management_system.entity.Customer;
//import org.springframework.security.core.GrantedAuthority;
//import org.springframework.security.core.userdetails.UserDetails;
//import java.util.Collection;
//import java.util.List;
//
//// this wrapper class is a pojo class and not a service class.
//
//public class UserPrinciple implements UserDetails {
//
//    private final Customer customer;
//    public UserPrinciple(Customer customer){
//        this.customer = customer;
//    }
//
//    @Override
//    public Collection<? extends GrantedAuthority> getAuthorities() {
//        return List.of();
//    }
//
//    @Override
//    public String getPassword() {
//        return this.customer.getPassword();
//    }
//
//    @Override
//    public String getUsername() {
//        return this.customer.getEmail();
//    }
//
//    @Override
//    public boolean isAccountNonExpired() {
//        return true;
//    }
//
//    @Override
//    public boolean isAccountNonLocked() {
//        return true;
//    }
//
//    @Override
//    public boolean isCredentialsNonExpired() {
//        return true;
//    }
//
//    @Override
//    public boolean isEnabled() {
//        return true;
//    }
//}
