package com.example.demoProject.game03;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
@Primary
public class MarioGame implements GameConsole{

    @Override
    public void game() {
        System.out.println("This is Mario Game!!");
    }

    @Override
    public void down() {
        System.out.println("Go Down !!");
    }

    @Override
    public void up() {
        System.out.println("Jump Up !!");
    }

    @Override
    public void left() {
        System.out.println("Turn Left !!");
    }

    @Override
    public void right() {
        System.out.println("Turn Right !!");
    }
}
