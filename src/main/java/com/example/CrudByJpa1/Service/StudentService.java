package com.example.CrudByJpa1.Service;

import com.example.CrudByJpa1.Dto.StudentDto;
import com.example.CrudByJpa1.Repository.StudentRepository;
import com.example.CrudByJpa1.model.Student;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {

    @Autowired
    StudentRepository sr;
    public List<Student> getAllStudents() {
        return sr.findAll();
    }

    public String addStudent(Student student) {
        sr.save(student);
        return "student added";
    }

    public Student getStudentbyRollNo(int rno) {
        return sr.findById(rno).orElse(new Student());
    }

    public String updateStudent(Student student) {
        sr.save(student);
        return "Student updated";
    }

    public String deleteAllStudents() {
        sr.deleteAll();
        return "All Student deleted successfully";
    }

    public String deleteStudentByRollNo(int roll) {
        sr.deleteById(roll);
        return "Student deleted successfully";
    }

    public List<Student> getAllStudentByGenderAndTech(String gender, String tech) {
        return sr.findByGenderAndTech(gender, tech);
    }

    public List<Student> getAllStudentByNameAndTech(String name, String tech) {
        return sr.findByNameAndTech(name,tech);
    }

    public List<Student> getStudentByTech(String tech) {
        return sr.findByTech(tech);
    }

    public List<Student> getStudentByGenAndTech(String gender, String tech) {
        return sr.findByGenAndTech(gender,tech);
    }

    public List<Student> getStudentByName() {
        return sr.findByName();
    }

    public StudentDto getStudentDtobyRollNo(int rno) {
        Student s=sr.findById(rno).orElseThrow();
        return convertStudentToDto(s);
    }

    public StudentDto convertStudentToDto(Student s) {
        StudentDto sd=new StudentDto();
        sd.setRno(s.getRno());
        sd.setName(s.getName());
        sd.setGender(s.getGender());
        sd.setTech(s.getTech());
        sd.setEmail(s.getEmail());
        return sd;
    }


    public StudentDto addStudentDto(StudentDto sd) {
        Student s=sr.save(convertDtoToStudent(sd));
        return convertStudentToDto(s);
    }

    public Student convertDtoToStudent(StudentDto sd){
        Student s=new Student();
        s.setRno(sd.getRno());
        s.setName(sd.getName());
        s.setGender(sd.getGender());
        s.setTech(sd.getTech());
        s.setEmail(sd.getEmail());
        return s;
    }


    public Page<Student> getAllPageStudent(int page, int size) {
        return sr.findAll(
                PageRequest.of(page, size)
        );
    }
}