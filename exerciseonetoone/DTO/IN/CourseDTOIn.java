package com.example.exerciseonetoone.DTO.IN;


import com.example.exerciseonetoone.Model.Teacher;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotEmpty;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CourseDTOIn {

    @NotEmpty(message = "name should not be empty ")
    private String name ;

}
