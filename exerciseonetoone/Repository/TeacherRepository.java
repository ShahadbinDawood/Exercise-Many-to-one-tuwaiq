package com.example.exerciseonetoone.Repository;

import com.example.exerciseonetoone.Model.Teacher;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TeacherRepository extends JpaRepository<Teacher ,Integer> {
    Teacher findTeachersById(Integer id);
    
}
