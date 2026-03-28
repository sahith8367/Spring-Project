package com.example.demoProject.game01;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class GameConfig {
    @Bean
    public GameConsole gameConsole(){
        var game = new MarioGame();
        return game;
    }
    @Bean
    public GameRunner game(GameConsole gameConsole){
        var game = new GameRunner(gameConsole);
        return game;
    }
}
