package com.example.sample_CI_CD.Service;


import com.example.sample_CI_CD.Entity.Student;
import com.example.sample_CI_CD.Repository.StudentRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class StudentService {

    @Autowired
   StudentRepo repo;

    public List<Student> getAllStudents() {
        return repo.findAll();
    }

    public Student addStudent(Student student) {
       return repo.save(student);
    }

    public Optional<Student> getStudentById(Long id) {
        return repo.findById(id);
    }


    public String updateStudent(Long id, Student student) {
        Student s1= repo.findById(id)
                .orElseThrow( () -> new RuntimeException ("student not found"));
        s1.setName(student.getName());
        s1.setCourse(student.getCourse());
        repo.save(s1);
        return "student updated";
    }

    public String deleteStudent(Long id) {
        repo.deleteById(id);
        return "student deleted";
    }
}
