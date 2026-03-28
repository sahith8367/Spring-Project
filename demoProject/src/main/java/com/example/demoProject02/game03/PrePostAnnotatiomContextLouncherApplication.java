package com.example.demoProject02.game03;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.stereotype.Component;

@Component
class Class1{
    Class2 class2;
    public Class1(Class2 class2){
        super();
        this.class2=class2;
    }
    @PostConstruct
    public void run(){
        class2.method1();
    }
    @PreDestroy
    public void run1(){
        class2.method2();
    }
}
@Component
class Class2{

    public void method1() {
        System.out.println(" This is Post Constructor");
    }

    public void method2() {
        System.out.println("This is Pre Destroyer");
    }
}

@Configuration
@ComponentScan
public class PrePostAnnotatiomContextLouncherApplication {
    public static void main(String[] args) {
        try(var context=new AnnotationConfigApplicationContext(PrePostAnnotatiomContextLouncherApplication.class)){

        }
        finally {
            System.out.println("Application is Closed !!");
        }
    }
}
