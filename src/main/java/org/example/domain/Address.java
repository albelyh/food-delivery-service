package org.example.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.*;

@Embeddable
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class Address {

    private String country;

    private String area;
    private String city;

    private String street;

    @Column(unique = true)
    private Integer building;

    @Column(unique = true)
    private String phone;
}
