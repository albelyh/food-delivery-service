package org.example.dto;

import jakarta.persistence.Column;
import lombok.Data;

@Data
public class AddressRequestDto {

    private String country;
    private String area;
    private String city;
    private String street;
    private Integer building;

}
