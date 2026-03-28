package com.example.demoProject.game02;

import com.example.demoProject.game01.GameConsole;

public class SuperContraGame implements GameConsole {

    @Override
    public void game() {
        System.out.println("This is Super Contra Game");
    }

    @Override
    public void down() {
        System.out.println("Go Down !!");
    }

    @Override
    public void up() {
        System.out.println(" Jump Up !!");
    }

    @Override
    public void left() {
        System.out.println("Turn Left !!");
    }

    @Override
    public void right() {
        System.out.println(" Turn Right !!");
    }
}
