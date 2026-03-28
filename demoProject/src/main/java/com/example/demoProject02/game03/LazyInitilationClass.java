package com.example.demoProject02.game03;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;

import java.util.Arrays;

@Component
@Lazy //without this it is call Eager Intiatilization ..
class Dependency1{
    Dependency2 dependency2;
    // this wont initilize until the bean class is called
    public Dependency1(Dependency2 dependency2){
        System.out.println("The initialization is Hapend");
        this.dependency2=dependency2;
    }
    public void run(){
        System.out.println("This thi Dependency1 Class ");
    }
}
@Component
class Dependency2{}
@Configuration
@ComponentScan
public class LazyInitilationClass {
    public static void main(String[] args) {
        var context = new AnnotationConfigApplicationContext(LazyInitilationClass.class);
        context.getBean(Dependency1.class);//without calling it .wont be initilised ..
    }
}
