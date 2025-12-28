package com.example.store.model;

import com.fasterxml.jackson.annotation.JsonIdentityInfo;
import com.fasterxml.jackson.annotation.JsonIdentityReference;
import com.fasterxml.jackson.annotation.ObjectIdGenerators;
import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.Nationalized;
import org.hibernate.validator.constraints.Length;

import java.util.List;
import java.util.Set;

@JsonIdentityInfo(generator = ObjectIdGenerators.PropertyGenerator.class, property = "id")
@Getter
@Setter
@NoArgsConstructor
@Entity
public class Customer {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

//    @Column(columnDefinition = "NVARCHAR(255)", nullable = false)
    @Nationalized
    @Column(nullable = false, length = 255)
    @NotBlank(message = "Name cannot be empty")
    private String fullName;

    @Email(message = "Email should be valid")
    private String email;

    @Length(min = 10)
    private String phone;

    //The mappedBy attribute tells Hibernate that the Address entity owns the relationship,
    // meaning the Address entity contains the foreign key. In the Address entity,
    // you specify customer (the name of the customer field in Address) as the owner of the relationship.
    @OneToOne(mappedBy = "customer",fetch = FetchType.EAGER,cascade = CascadeType.ALL)
    @JsonIdentityReference(alwaysAsId = true)
    Address address;

    @OneToMany(mappedBy = "customer",fetch = FetchType.EAGER,cascade = CascadeType.ALL)
    @JsonIdentityReference(alwaysAsId = true)
    private Set<Order> orders;
}
