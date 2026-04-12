package com.rest.web.service.restful_web_service.user;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
public class UserResources {
    @Autowired
    private UsersDaoServices service;
    //To get all users Details ...
    @GetMapping("/users")
    public List<User> findAll(){
        return service.findAll();
    }
    //To Get a Specific User using their Id...
    @GetMapping("/users/{id}")
    public User findById(@PathVariable int id){
        User user = service.findById(id);
//        if(user==null)
//            throw new UserNotFoundException("id:"+id);

        return service.findById(id);
    }

    @PostMapping("/users")
    public User createUser(@Valid @RequestBody User user){
         return service.addUser(user);
    }
    @DeleteMapping("/users/{id}")
    public void deleteById(@PathVariable int id){
        service.deleteById(id);
    }
}
