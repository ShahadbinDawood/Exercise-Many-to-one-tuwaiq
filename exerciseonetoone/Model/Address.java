package com.example.exerciseonetoone.Model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.*;

@Entity
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class Address {
    @Id
    private Integer id ;
    @Column(nullable = false )
    @NotEmpty(message = "area should not be empty ")
    private String area ;
    @Column(nullable = false )
    @NotEmpty(message = "street should not be empty ")
    private String street ;
    @NotNull(message = "building Number should not be empty ")
    @Positive
    private Integer buildingNumber ;
    @OneToOne
    @MapsId
    @JoinColumn(name = "teacher_id")
    @JsonIgnore
    private Teacher teacher;

}
