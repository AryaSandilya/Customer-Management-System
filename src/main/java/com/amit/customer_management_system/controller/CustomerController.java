package com.amit.customer_management_system.controller;
import com.amit.customer_management_system.entity.Customer;
import com.amit.customer_management_system.service.CustomerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/customer")
public class CustomerController {

    private final CustomerService customerService;

    @Autowired
    public CustomerController(CustomerService customerService) {
        this.customerService = customerService;
    }

    @GetMapping("/test")
    String test(){
        return "this test is working fine from customer controller nik";
    }

    @PostMapping("/")
    ResponseEntity <Customer> addCustomer(@RequestBody Customer customer){
        Customer savedCustomer = customerService.saveCustomer(customer);
        return new ResponseEntity<>(savedCustomer, HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    ResponseEntity <Customer> getCustomer( @PathVariable Long id){
        Customer customer =  customerService.findCustomer(id);
        return new ResponseEntity<>(customer, HttpStatus.OK);
    }

    @PutMapping("/")
    ResponseEntity <Customer> updateCustomer(@RequestBody Customer customer){
        Customer updatedCustomer = customerService.updateCustomer(customer);
        return new ResponseEntity<Customer>(updatedCustomer, HttpStatus.OK);
    }

    @DeleteMapping("/")
    ResponseEntity <Customer> deleteCustomer(@RequestBody String customerId){
        customerService.deleteCustomer(customerId);
        return ResponseEntity.noContent().build();
    }
}
