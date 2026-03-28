package com.example.demoProject.game03;

import org.springframework.context.annotation.*;

import java.util.Arrays;

@Configuration
@ComponentScan("com.example.demoProject.game03")
public class GameApp {

    public static void main(String[] args) {
        var context = new AnnotationConfigApplicationContext(GameApp.class);
        context.getBean(GameRunner.class).run();
        Arrays.stream(context.getBeanDefinitionNames()).forEach(System.out::println);
    }
}
