package com.example.store.model;


import com.fasterxml.jackson.annotation.JsonIdentityInfo;
import com.fasterxml.jackson.annotation.JsonIdentityReference;
import com.fasterxml.jackson.annotation.ObjectIdGenerators;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Set;
//give jackson identity for objects
@JsonIdentityInfo(generator = ObjectIdGenerators.PropertyGenerator.class, property = "id")
@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "store_order")
public class Order {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Double amount;
    private String orderBy;

    @ManyToOne
    //when serializing relations,output only the id not full object
    @JsonIdentityReference(alwaysAsId = true)
    @JoinColumn(name="customer_id",referencedColumnName = "id")
        private Customer customer;

    @ManyToMany(mappedBy = "orders",fetch = FetchType.EAGER)
    @JsonIdentityReference(alwaysAsId = true)
    private Set<Product> products;
}
