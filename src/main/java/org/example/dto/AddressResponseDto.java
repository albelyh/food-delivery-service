package org.example.dto;

import lombok.Data;

@Data
public class AddressResponseDto {

    private String country;
    private String area;
    private String city;
    private String street;
    private Integer building;

}
