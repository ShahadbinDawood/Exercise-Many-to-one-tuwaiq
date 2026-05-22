package com.example.exerciseonetoone.DTO.Out;

import com.example.exerciseonetoone.Model.Teacher;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@AllArgsConstructor
@NoArgsConstructor
@Data
public class AddressDTOOut {

    private Integer addressId;

    private String area ;

    private String street ;

    private Integer buildingNumber ;



}
