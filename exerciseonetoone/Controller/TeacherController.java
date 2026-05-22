package com.example.exerciseonetoone.Controller;

import com.example.exerciseonetoone.Api.ApiResponse;
import com.example.exerciseonetoone.DTO.IN.TeacherDTOIn;
import com.example.exerciseonetoone.DTO.Out.TeacherDTOOut;
import com.example.exerciseonetoone.Model.Teacher;
import com.example.exerciseonetoone.Service.TeacherService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/teacher")
@RequiredArgsConstructor
public class TeacherController {
    private final TeacherService teacherService;
    @GetMapping("/all")
    public ResponseEntity<?> getAllTeacher() {
        return ResponseEntity.status(200).body(teacherService.getAllTeacher());
    }
    @GetMapping("/get/{id}")
    public ResponseEntity<?> getTeacher(@PathVariable Integer id) {
        return ResponseEntity.status(200).body(teacherService.getTeacher(id));
    }
    @PostMapping("/add")
    public ResponseEntity<?> addTeacher(@RequestBody @Valid TeacherDTOIn teacher ) {

        teacherService.addTeacher(teacher);
        return ResponseEntity.status(200).body(new ApiResponse("Teacher added successfully"));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateTeacher(@PathVariable Integer id, @RequestBody @Valid TeacherDTOIn teacher) {

        teacherService.updateTeacher(id ,teacher);
        return ResponseEntity.status(200).body(new ApiResponse("Teacher updated successfully"));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteTeacher(@PathVariable Integer id) {
        teacherService.deleteTeacher(id);
        return ResponseEntity.status(200).body(new ApiResponse("Teacher deleted successfully"));
    }

}
