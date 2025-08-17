package org.example.domain;

import jakarta.persistence.*;
import lombok.*;


import java.util.List;

@Entity
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "restaurants")
public class Restaurant {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "rest_name")
    private String restName;

    @Column(name = "rating")
    private Double rating;

    @Embedded
    private Address address;

    @ManyToMany(cascade = CascadeType.PERSIST)
    @JoinTable(name = "rest_menu",
            joinColumns = @JoinColumn(name = "restaurant_id"),
            inverseJoinColumns = @JoinColumn(name = "menu_id")
    )
    private List<Menu> menuList;

    @OneToMany(mappedBy = "restaurant", cascade = CascadeType.ALL)
    List<DeliveryZone> delivery;

    @ManyToMany(cascade = CascadeType.PERSIST)
    @JoinTable(name = "rest_payments",
            joinColumns = @JoinColumn(name = "restaurant_id"),
            inverseJoinColumns = @JoinColumn(name = "payment_id")

    )
    private List<Payment> payments;
}
