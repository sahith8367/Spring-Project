package com.example.demoProject02.game01;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.stereotype.Component;

import java.lang.reflect.AnnotatedParameterizedType;
import java.util.Arrays;
@Component
class YourBusinessLogic{
    Dependency1 dependency1;
    public YourBusinessLogic(Dependency1 dependency1){
        this.dependency1 =dependency1;
    }
    @Autowired
    Dependency2 dependency2;
    Dependency3 dependency3;
    public void setDependency3(Dependency3 dependency3) {
        this.dependency3=dependency3;

    }
}
@Component
class Dependency1{}
@Component
class Dependency2{}
@Component
class Dependency3{}
@Configuration
@ComponentScan
public class GameApp {
    public static void main(String[] args) {
        var context = new AnnotationConfigApplicationContext(GameApp.class);
        context.getBean(GameRunner.class).run();
        Arrays.stream(context.getBeanDefinitionNames()).forEach(System.out::println);
    }
}
