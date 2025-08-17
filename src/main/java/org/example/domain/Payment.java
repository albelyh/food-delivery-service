package org.example.domain;

import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Entity
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "payments")
public class Payment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "payment_method")
    @Enumerated(EnumType.STRING)
    private PaymentMethod paymentMethod;

    @ManyToMany(cascade = CascadeType.PERSIST)
    @JoinTable(name = "rest_payments",
            joinColumns = @JoinColumn(name = "payment_id "),
            inverseJoinColumns = @JoinColumn(name = "restaurant_id")

    )
    private List<Restaurant> restaurants;
}
