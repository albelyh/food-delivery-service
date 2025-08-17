package org.example.domain;

import jakarta.persistence.*;
import lombok.*;


import java.time.Duration;
import java.util.ArrayList;
import java.util.List;


@Entity
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "menu")
public class Menu  {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    @Column(name = "name_Dish")
    private String nameDish;


    @Column(name = "description")
    private String description;

    @Column(name = "price")
    private Integer price;


    @Column(name = "cooking_Time")
    private Duration cookingTime;


    @ManyToMany(cascade = CascadeType.PERSIST)
    @JoinTable(name = "rest_menu",
            joinColumns = @JoinColumn(name = "menu_id"),
            inverseJoinColumns = @JoinColumn(name = "restaurant_id")
    )
    private List<Restaurant> restaurants = new ArrayList<>();


}
