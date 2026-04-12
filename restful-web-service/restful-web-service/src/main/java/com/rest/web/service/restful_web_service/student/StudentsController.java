package com.rest.web.service.restful_web_service.student;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@RestController
public class StudentsController {
    @Autowired
    private StudentServices services;
    @PostMapping("/students")
    public Students addStudent(@RequestBody Students students){
        return services.addStudent(students);
    }
    @GetMapping("/students")
    public List<Students> findAll(){
        return services.findAll();
    }
    @GetMapping("/students/{id}")
    public Optional<Students> findById(@PathVariable int id){
        return services.findById(id);
    }
    @DeleteMapping("/students/{id}")
    public void deleteById(@PathVariable int id){
        services.deleteById(id);
    }
    @PutMapping("student/{id}")
    public Optional<Students> updateStudent(@PathVariable int id,@RequestBody Students students){
        return services.updateStudent(id,students);
    }
}
