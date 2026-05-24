package com.example.MiniMart.Customers;


import com.example.MiniMart.Orders.OrderEntity;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "customers")
public class CustomerEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id")
    private String customerId;

    @Column(name = "name", length = 100)
    private String customerName;

    @Column(name = "phone", length = 10)
    private String customerPhone;

    @Column(length = 150)
    private String customerEmail;

    @OneToMany(mappedBy = "customerEntity")
    @JsonIgnore
    private List<OrderEntity> orders;

}
