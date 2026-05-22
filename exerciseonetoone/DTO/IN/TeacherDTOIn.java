package com.example.exerciseonetoone.DTO.IN;

import jakarta.persistence.Column;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class TeacherDTOIn {
    @NotEmpty(message = "name should not be empty ")
    private String name ;
    @NotNull(message = "age should not be empty ")
    @Positive
    @Min(21)
    private Integer age ;
    @Email
    @NotEmpty(message = "Email should not be empty ")
    private String email ;
    @NotNull(message = "salary should not be empty ")
    @Positive
    private Integer salary ;
}
