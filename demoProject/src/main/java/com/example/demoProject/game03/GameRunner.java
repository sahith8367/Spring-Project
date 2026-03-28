package com.example.demoProject.game03;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.stereotype.Component;

@Component
public class GameRunner {
    GameConsole game;
    public GameRunner(@Qualifier("PacManGame")GameConsole gameConsole){
        this.game=gameConsole;
    }
    public void run(){
        game.game();
        game.up();
        game.down();
        game.left();
        game.right();
    }
}
