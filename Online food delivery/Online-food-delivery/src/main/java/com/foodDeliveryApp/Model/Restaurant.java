package com.foodDeliveryApp.Model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class Restaurant {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    private User Owner;

    private String description;
    private String cuisineType;

    @OneToMany
    private List<Address> address;

    @Embedded
    private ContactInfo contactInfo;

    private String openingHours;

    @OneToMany(mappedBy = "restaurant" , cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Order> orders = new ArrayList<>();

    @ElementCollection
    @Column(length = 1000)
    private List<String> images;

    private LocalDate registrationDate;

    private boolean open;

    @JsonIgnore
    @OneToMany(mappedBy = "restaurant" , cascade = CascadeType.ALL)
    private List<Food> food = new ArrayList<>();

}
