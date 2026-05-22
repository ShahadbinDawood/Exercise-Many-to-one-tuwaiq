package com.example.exerciseonetoone.DTO.Out;

import com.example.exerciseonetoone.Model.Address;
import com.example.exerciseonetoone.Model.Course;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Set;
@AllArgsConstructor
@NoArgsConstructor
@Data
public class TeacherDTOOut {
    private Integer teacherId;
    private String name ;

    private Integer age ;

    private String email ;

    private Integer salary ;
    private AddressDTOOut address;
    private Set<CourseDTOOut> courses;

}
