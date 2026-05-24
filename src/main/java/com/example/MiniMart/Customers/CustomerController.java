package com.example.MiniMart.Customers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/customer")
public class CustomerController {

    @Autowired
    private CustomerInterface customerInterface;

    @PostMapping("/addcustomer")
    public CustomerEntity addcustomer(@RequestBody CustomerEntity customerEntity){
        return customerInterface.addcustomer(customerEntity);
    }

    @PutMapping("/updatecustomer/{customerId}")
    public CustomerEntity updatecustomer(@PathVariable String customerId, @RequestBody CustomerEntity customerEntity){
        return customerInterface.updatecustomer(customerId, customerEntity);
    }

    @GetMapping("/viewcustomers")
    public List<CustomerEntity> viewcustomers(){
        return customerInterface.viewcustomer();
    }

}
