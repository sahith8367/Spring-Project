package com.example.demoProject02.game03;

import org.springframework.beans.factory.config.ConfigurableBeanFactory;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component
class ClassA{}
@Component
@Scope(value = ConfigurableBeanFactory.SCOPE_PROTOTYPE)
class ClassB{}
@Configuration
@ComponentScan
public class ProtoTypeScope {
    public static void main(String[] args) {
        try(var context = new AnnotationConfigApplicationContext(ProtoTypeScope.class)){
            System.out.println(context.getBean(ClassA.class));
            System.out.println(context.getBean(ClassA.class));
            System.out.println(context.getBean(ClassB.class));
            System.out.println(context.getBean(ClassB.class));
            System.out.println(context.getBean(ClassB.class));

        }
    }
}
