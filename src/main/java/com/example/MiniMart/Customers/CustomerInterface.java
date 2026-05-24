package com.example.MiniMart.Customers;

import java.util.List;

public interface CustomerInterface {
    CustomerEntity addcustomer(CustomerEntity customerEntity);

    CustomerEntity updatecustomer(String customerId, CustomerEntity customerEntity);

    List<CustomerEntity> viewcustomer();
}
