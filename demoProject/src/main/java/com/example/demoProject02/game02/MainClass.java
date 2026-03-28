package com.example.demoProject02.game02;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

import java.util.Arrays;

@Configuration
@ComponentScan
public class MainClass {
    public static void main(String[] args) {
        var context = new AnnotationConfigApplicationContext(MainClass.class);
        Arrays.stream(context.getBeanDefinitionNames()).forEach(System.out::println);
        System.out.println(context.getBean(DataCenter.class).findMax());
    }
}
