package com.example.exerciseonetoone.DTO.Out;


import com.example.exerciseonetoone.Model.Teacher;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;


@Data
@NoArgsConstructor
@AllArgsConstructor
public class CourseDTOOut {

    private Integer CourseId ;

    private String name ;

}
