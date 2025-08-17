package org.example.dto;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.example.domain.Restaurant;

@Data
public class DeliveryRequestDto {

    private String city;
    private String street;
    private Integer building;

}
