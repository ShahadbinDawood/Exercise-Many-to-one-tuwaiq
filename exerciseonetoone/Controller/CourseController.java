package com.example.exerciseonetoone.Controller;

import com.example.exerciseonetoone.Api.ApiResponse;
import com.example.exerciseonetoone.DTO.IN.CourseDTOIn;
import com.example.exerciseonetoone.Service.CourseService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/course")
@RequiredArgsConstructor
public class CourseController {
    private final CourseService courseService;

    @GetMapping("/all")
    public ResponseEntity<?> getAllCourse() {
        return ResponseEntity.status(200).body(courseService.getAllCourse());
    }

    @PostMapping("/add/{teacherId}")
    public ResponseEntity<?> addCourse(@PathVariable Integer teacherId, @RequestBody @Valid CourseDTOIn dto)
    {

        courseService.addCourse(teacherId, dto);
        return ResponseEntity.status(201).body(new ApiResponse("Course added successfully"));
    }

    @PutMapping("/update/{courseId}")
    public ResponseEntity<?> updateCourse(@PathVariable Integer courseId, @RequestBody @Valid CourseDTOIn dto) {
        courseService.updateCourse(courseId, dto);
        return ResponseEntity.status(200).body(new ApiResponse("Course updated successfully"));
    }

    @DeleteMapping("/delete/{courseId}")
    public ResponseEntity<?> deleteCourse(@PathVariable Integer courseId) {
        courseService.deleteCourse(courseId);
        return ResponseEntity.status(200).body(new ApiResponse("Course deleted successfully"));
    }
    @GetMapping("/{courseId}/teacher-name")
    public ResponseEntity<String> getTeacherNameByCourseId(@PathVariable Integer courseId) {
        String teacherName = courseService.getTeacherNameByCourseId(courseId);
        return ResponseEntity.ok(teacherName);
    }
}