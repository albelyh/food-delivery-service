package org.example.dto;

import lombok.Data;
import org.example.domain.Address;

@Data
public class RestResponseDto {

    private String restName;
    private Double rating;
    private Address address;

}
