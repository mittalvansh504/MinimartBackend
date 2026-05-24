package com.example.MiniMart.Customers;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CustomerImple implements CustomerInterface{

    @Autowired
    private CustomerRepository customerRepository;

    @Override
    public CustomerEntity addcustomer(CustomerEntity customerEntity) {
        CustomerEntity customerEntity1 = new CustomerEntity();

        customerEntity1.setCustomerName(customerEntity.getCustomerName());
        customerEntity1.setCustomerPhone(customerEntity.getCustomerPhone());
        customerEntity1.setCustomerEmail(customerEntity.getCustomerEmail());

        return customerRepository.save(customerEntity1);
    }

    @Override
    public CustomerEntity updatecustomer(String customerId, CustomerEntity customerEntity) {
        CustomerEntity existingcustomer = customerRepository.findById(customerId).orElse(null);

        if(existingcustomer != null){
            existingcustomer.setCustomerName(customerEntity.getCustomerName());
            existingcustomer.setCustomerPhone(customerEntity.getCustomerPhone());
            existingcustomer.setCustomerEmail(customerEntity.getCustomerEmail());
            return customerRepository.save(existingcustomer);
        }

        return null;
    }

    @Override
    public List<CustomerEntity> viewcustomer() {
            return customerRepository.findAll();
    }
}
