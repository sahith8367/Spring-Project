package com.example.demoProject.game02;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class GameApp {
    public static void main(String[] args) {

        var context = new AnnotationConfigApplicationContext(GameConfig.class);
        context.getBean(GameConsole.class).up();
        context.getBean(GameRunner.class).run();
    }
}
