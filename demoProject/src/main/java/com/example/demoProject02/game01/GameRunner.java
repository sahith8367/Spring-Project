package com.example.demoProject02.game01;

import org.springframework.stereotype.Component;

@Component
public class GameRunner {
    GameConsole game;
    public GameRunner(GameConsole gameConsole){
        this.game=gameConsole;
    }
    public void run(){
        System.out.println("Welcome to Games *******");
        game.start();
    }
}
