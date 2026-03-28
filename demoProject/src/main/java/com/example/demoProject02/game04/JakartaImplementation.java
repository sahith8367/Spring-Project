package com.example.demoProject02.game04;


import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import java.util.Arrays;

public class JakartaImplementation {
    public static void main(String[] args) {
        try(var context = new ClassPathXmlApplicationContext("ContextConfig.xml")){
            Arrays.stream(context.getBeanDefinitionNames()).forEach(System.out::println);
            System.out.println(context.getBean("name"));
        }
    }
}
