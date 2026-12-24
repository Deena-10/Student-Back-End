package com.example.sample_CI_CD.Controller;
import com.example.sample_CI_CD.Entity.Student;
import com.example.sample_CI_CD.Service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
public class StudentController {

    @Autowired
    StudentService studentService;

    @GetMapping("/students")
    public String greeting(){
        return "Merry Christmas";
    }

    @GetMapping("/students")
    public List<Student> getAllStudents(){
        return studentService.getAllStudents();
    }

    @PostMapping("/addstudents")
    public  String  addStudent(@RequestBody Student student){
        studentService.addStudent(student);
        return  "student added";
    }

    @GetMapping("/students/{id}")
    public Optional<Student> getbyStudentId(@PathVariable Long id){
        return  studentService.getStudentById(id);
    }

    @PutMapping("/students/{id}")
    public String updateStudent(@PathVariable Long id,@RequestBody Student student){
        return  studentService.updateStudent(id,student);
    }

    @DeleteMapping("/students/{id}")
    public String deleteStudent(@PathVariable Long id){
        return studentService.deleteStudent(id);
    }

}
