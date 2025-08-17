package org.example.dto;

import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.Duration;

@Setter
@Getter
@NoArgsConstructor
public class MenuResponseDto {


    private String nameDish;
    private String description;
    private Integer price;
    private String cookingTime;

}
