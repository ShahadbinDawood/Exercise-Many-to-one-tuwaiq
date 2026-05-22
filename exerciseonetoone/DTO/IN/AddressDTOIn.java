package com.example.exerciseonetoone.DTO.IN;

import com.example.exerciseonetoone.Model.Teacher;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@NoArgsConstructor
@AllArgsConstructor
public class AddressDTOIn {


    @NotEmpty(message = "area should not be empty ")
    private String area ;

    @NotEmpty(message = "street should not be empty ")
    private String street ;
    @NotNull(message = "building Number should not be empty ")
    @Positive
    private Integer buildingNumber ;


}
