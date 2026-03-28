package com.example.demoProject02.game01;

import org.springframework.stereotype.Component;

@Component
public class SuperContraGame implements GameConsole{
    @Override
    public void game() {
        System.out.println("This is SuperContraGame !!");
    }

    @Override
    public void start() {
        System.out.println("This SuperContra Game is Running");
    }
}
