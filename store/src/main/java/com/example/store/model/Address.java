package com.example.store.model;

import com.fasterxml.jackson.annotation.JsonIdentityInfo;
import com.fasterxml.jackson.annotation.JsonIdentityReference;
import com.fasterxml.jackson.annotation.ObjectIdGenerators;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@JsonIdentityInfo(generator = ObjectIdGenerators.PropertyGenerator.class, property = "id")
@Getter
@Setter
@NoArgsConstructor
@Entity
public class Address {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String city;
    private String country;
    private String street;


    //name = "customer_id": Specifies the name of the foreign key column in the Address table.
    //= "id": Specifies the column(pk) in the Customer table that the foreign key references
    @OneToOne
    @JoinColumn(name="customer_id",referencedColumnName="id")
    @JsonIdentityReference(alwaysAsId = true)
    Customer customer;
}
