package com.example.demoProject.game02;

import com.example.demoProject.game02.GameConsole;

public class GameRunner {
    GameConsole gameConsole;
    public GameRunner(GameConsole gameConsole){
        this.gameConsole=gameConsole;
    }
    void run(){
        gameConsole.game();
        gameConsole.up();
        gameConsole.down();
        gameConsole.right();
        gameConsole.left();
    }
}
