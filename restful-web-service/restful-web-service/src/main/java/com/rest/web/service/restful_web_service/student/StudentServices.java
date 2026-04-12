package com.rest.web.service.restful_web_service.student;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class StudentServices {
    private StudentRepository repository;
    public StudentServices(StudentRepository repository){
        this.repository=repository;
    }
    public Students addStudent(Students students){
        return repository.save(students);
    }
    public List<Students> findAll(){
        return repository.findAll();
    }
    public Optional<Students> findById(int id){
        return repository.findById(id);
    }
    public void deleteById(int id){
        repository.deleteById(id);
    }
    public Optional<Students> updateStudent(int id,Students students){
        return repository.findById(id)
                .map(items -> {
                            items.setName(students.getName());
                            items.setBirthDate(students.getBirthDate());
                            System.out.println(items.toString());
                            return repository.save(items);
                        }
                        );
    }
}
