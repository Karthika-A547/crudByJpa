package com.example.CrudByJpa1.Controller;

import com.example.CrudByJpa1.Dto.StudentDto;
import com.example.CrudByJpa1.Service.StudentService;
import com.example.CrudByJpa1.model.Student;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.repository.query.Param;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("student")

public class StudentController {

    @Autowired
    StudentService s;

    @GetMapping("students")
    public List<Student> getAllStudents(){
        return s.getAllStudents();
    }

    @GetMapping("{rno}")
    public Student getStudentbyRollNo(@PathVariable("rno") int roll){
        return s.getStudentbyRollNo(roll);
    }

    @PostMapping("add")
    public String addStudents(@Valid @RequestBody Student student){
        return s.addStudent(student);

    }

    @PutMapping("update")
    public String updateStudent(@RequestBody Student student){
        return s.updateStudent(student);
    }

    @DeleteMapping("students")
    public String deleteAllStudents(){
        return s.deleteAllStudents();
    }

    @DeleteMapping("{rno}")
    public String deleteStudentByRollNo(@PathVariable("rno") int roll){
        return s.deleteStudentByRollNo(roll);
    }

    @GetMapping("/students/custom1")
    public List<Student> getStudentByGenderAndTech(@Param("gender")String gender,
                                                   @Param("tech")String tech){
        return s.getAllStudentByGenderAndTech(gender,tech);
    }

    @GetMapping("/students/custom2")
    public List<Student> getStudentByNameAndTech(@Param("name")String name,
                                                   @Param("tech")String tech){
        return s.getAllStudentByNameAndTech(name,tech);
    }

    @GetMapping("/students/{tech}")
    public List<Student> getStudentByTech(@PathVariable("tech") String tech){
        return s.getStudentByTech(tech);
    }

    //Native Query
    @PostMapping("students/filter")
    public List<Student> getStudentByGenAndTech(
                                         @Param("gender")String gender,
                                         @Param("tech")String tech)
    {
        return s.getStudentByGenAndTech(gender,tech);
    }

    //jpql
    @GetMapping("/students/name")
    public List<Student> getStudentByName(){
        return s.getStudentByName();
    }


    @GetMapping("dto/{rno}")
    public StudentDto getStudentDtoByRollNo(@PathVariable("rno")int roll){
        return s.getStudentDtobyRollNo(roll);
    }

    @PostMapping("dto/add")
    public StudentDto addStudentDto (@Valid @RequestBody StudentDto studentDto){
        return s.addStudentDto(studentDto);
    }
    @GetMapping("page/students")
    public Page<Student> getAllPageStudent(@RequestParam("page")int page,
                                           @RequestParam("size")int size){
        return s.getAllPageStudent(page,size);
    }

}