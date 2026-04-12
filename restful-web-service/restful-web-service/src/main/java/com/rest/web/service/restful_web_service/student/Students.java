package com.rest.web.service.restful_web_service.student;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.validation.constraints.Past;
import jakarta.validation.constraints.Size;

import java.time.LocalDateTime;

@Entity
public class Students {
    @Id
    private Integer id;
    @Size(min = 2)
    private String name;
    @Past
    private LocalDateTime birthDate;
    public Students(){

    }
    public Students(Integer id, String name, LocalDateTime birthDate) {
        super();
        this.id = id;
        this.name = name;
        this.birthDate = birthDate;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public LocalDateTime getBirthDate() {
        return birthDate;
    }

    public void setBirthDate(LocalDateTime birthDate) {
        this.birthDate = birthDate;
    }

    @Override
    public String toString() {
        return "Students{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", birthDate=" + birthDate +
                '}';
    }

//    public static void main(String[] args) {
//        Students obj = new Students(01,"Sahith",LocalDateTime.now().minusYears(24));
//        System.out.println(obj.toString());
//    }
}
