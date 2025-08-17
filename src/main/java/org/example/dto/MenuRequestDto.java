package org.example.dto;

import lombok.*;

import java.time.Duration;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class MenuRequestDto {


    private String nameDish;
    private String description;
    private Integer price;
    private Duration cookingTime;


}
