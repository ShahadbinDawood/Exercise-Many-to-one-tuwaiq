package com.example.exerciseonetoone.Service;

import com.example.exerciseonetoone.Api.ApiException;
import com.example.exerciseonetoone.DTO.IN.CourseDTOIn;
import com.example.exerciseonetoone.DTO.Out.CourseDTOOut;
import com.example.exerciseonetoone.DTO.Out.TeacherDTOOut;
import com.example.exerciseonetoone.Model.Course;
import com.example.exerciseonetoone.Model.Teacher;
import com.example.exerciseonetoone.Repository.CourseRepository;
import com.example.exerciseonetoone.Repository.TeacherRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CourseService {
    private final CourseRepository courseRepository;
    private  final TeacherRepository teacherRepository;
    public CourseDTOOut convertToDTO(Course course){

       return new CourseDTOOut(course.getId(),course.getName() );
    }
    public List<CourseDTOOut> getAllCourse(){
        List<CourseDTOOut> courseDTOOuts = new ArrayList<>();
        for(Course c :courseRepository.findAll()){
            courseDTOOuts.add(convertToDTO(c));
        }
        return courseDTOOuts;
    }
    public  void addCourse(Integer teacherId , CourseDTOIn courseDTOIn){
        Teacher teacher= teacherRepository.findTeachersById(teacherId);
        if (teacher==null){
            throw new ApiException("teacher not found");
        }
        Course course = new Course();
        course.setName(courseDTOIn.getName());
        course.setTeacher(teacher);
        courseRepository.save(course);
    }
    public  void updateCourse(Integer courseId , CourseDTOIn courseDTOIn){
        Course course = courseRepository.findCourseById(courseId);
        if (course==null){
            throw new ApiException("course not found");
        }
        course.setName(courseDTOIn.getName());
        courseRepository.save(course);
    }
    public  void deleteCourse(Integer courseId ){
        Course course = courseRepository.findCourseById(courseId);
        if (course==null){
            throw new ApiException("course not found");
        }

        courseRepository.delete(course);
    }
    public String getTeacherNameByCourseId (Integer CourseId){
        Course course = courseRepository.findCourseById(CourseId);
        if (course==null){
            throw new ApiException("course not found");
        }
        if (course.getTeacher() == null) {
            throw new ApiException("No teacher assigned to this course");
        }
        return course.getTeacher().getName();
    }

}
