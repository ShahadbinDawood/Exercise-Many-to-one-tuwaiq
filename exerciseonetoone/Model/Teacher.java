package com.example.exerciseonetoone.Model;

import jakarta.persistence.*;
import lombok.*;

import java.util.Set;

@Entity
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class Teacher {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id ;
    @Column(nullable = false )

    private String name ;
    @Column(nullable = false )
    private Integer age ;
    @Column(nullable = false , unique = true)
    private String email ;
    @Column(nullable = false )
    private Integer salary ;
    @OneToOne(mappedBy = "teacher" , cascade = CascadeType.ALL)
    private Address address;
    @OneToMany(mappedBy = "teacher" , cascade = CascadeType.ALL)
    private Set<Course> courses;
}
