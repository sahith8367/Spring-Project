package com.example.demoProject.game01;

public class MarioGame implements GameConsole{
    @Override
    public void game() {
        System.out.println("Mario Game !!");
    }

    @Override
    public void down() {
        System.out.println("Down !!");
    }

    @Override
    public void up() {
        System.out.println("Up !!");
    }

    @Override
    public void left() {
        System.out.println("Left !!");
    }

    @Override
    public void right() {
        System.out.println("Right !!");
    }
}
