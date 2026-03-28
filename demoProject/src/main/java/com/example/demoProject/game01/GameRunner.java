package com.example.demoProject.game01;

public class GameRunner {
    GameConsole gameConsole;
    public GameRunner(GameConsole gameConsole){
        this.gameConsole=gameConsole;
    }
    public void run(){
        System.out.println(" this is Runner Class !!");
        gameConsole.down();
        gameConsole.up();
        gameConsole.left();
        gameConsole.right();
    }
}
