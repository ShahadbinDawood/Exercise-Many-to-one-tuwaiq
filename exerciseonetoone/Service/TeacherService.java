package com.example.exerciseonetoone.Service;

import com.example.exerciseonetoone.Api.ApiException;
import com.example.exerciseonetoone.DTO.IN.TeacherDTOIn;
import com.example.exerciseonetoone.DTO.Out.AddressDTOOut;
import com.example.exerciseonetoone.DTO.Out.CourseDTOOut;
import com.example.exerciseonetoone.DTO.Out.TeacherDTOOut;
import com.example.exerciseonetoone.Model.Course;
import com.example.exerciseonetoone.Model.Teacher;
import com.example.exerciseonetoone.Repository.TeacherRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Service
@RequiredArgsConstructor
public class TeacherService {
    private  final TeacherRepository teacherRepository;
    public List<TeacherDTOOut> getAllTeacher() {
        List<TeacherDTOOut> result = new ArrayList<>();
        for (Teacher t : teacherRepository.findAll()) {
            result.add(convertToDTO(t));
        }
        return result;
    }

    public TeacherDTOOut getTeacher(Integer id) {
        Teacher teacher = teacherRepository.findTeachersById(id);
        if (teacher == null) throw new ApiException("Teacher not found");
        return convertToDTO(teacher);
    }

    public void addTeacher(TeacherDTOIn dto) {

        Teacher teacher = new Teacher();
        teacher.setName(dto.getName());
        teacher.setAge(dto.getAge());
        teacher.setEmail(dto.getEmail());
        teacher.setSalary(dto.getSalary());
        if (teacher.getAddress() != null) {
            teacher.getAddress().setTeacher(teacher);
        }
        teacherRepository.save(teacher);
    }
    public void updateTeacher(Integer id, TeacherDTOIn dto) {
        Teacher teacher = teacherRepository.findTeachersById(id);
        if (teacher == null) throw new ApiException("Teacher not found");
        teacher.setName(dto.getName());
        teacher.setAge(dto.getAge());
        teacher.setEmail(dto.getEmail());
        teacher.setSalary(dto.getSalary());
        if (teacher.getAddress() != null) {
            teacher.getAddress().setTeacher(teacher);
        }
        teacherRepository.save(teacher);
    }

    public void deleteTeacher(Integer id) {
        Teacher teacher = teacherRepository.findTeachersById(id);
        if (teacher == null) throw new ApiException("Teacher not found");
        teacherRepository.delete(teacher);
    }

    public TeacherDTOOut convertToDTO(Teacher teacher) {

        AddressDTOOut addressDTO = null;
        if (teacher.getAddress() != null) {
            addressDTO = new AddressDTOOut(
                    teacher.getAddress().getId(),
                    teacher.getAddress().getArea(),
                    teacher.getAddress().getStreet(),
                    teacher.getAddress().getBuildingNumber()

            );
        }
        Set<CourseDTOOut> coursesDTO = null;
        if (teacher.getCourses() != null && !teacher.getCourses().isEmpty()) {
            coursesDTO = new HashSet<>();
            for (Course c : teacher.getCourses()) {
                coursesDTO.add(new CourseDTOOut(c.getId(), c.getName()));
            }
        }
        return new TeacherDTOOut(
                teacher.getId(),
                teacher.getName(),
                teacher.getAge(),
                teacher.getEmail(),
                teacher.getSalary(),
                addressDTO,
                coursesDTO
        );
    }


}
