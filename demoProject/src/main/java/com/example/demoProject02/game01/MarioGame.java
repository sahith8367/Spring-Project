package com.example.demoProject02.game01;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
@Primary
public class MarioGame implements GameConsole{
    @Override
    public void game() {
        System.out.println("This is Mario Game");
    }

    @Override
    public void start() {
        System.out.println("The Mario Game is Running");
    }
}
