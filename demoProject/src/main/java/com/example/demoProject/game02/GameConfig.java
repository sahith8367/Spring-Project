package com.example.demoProject.game02;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;


    @Configuration
    public class GameConfig {
        @Bean
        public GameConsole gameConsole(){
            return new MarioGame();
        }
        @Bean
        public GameRunner gameRunner(GameConsole gameConsole){
            var game = new GameRunner(gameConsole);
            return game;
        }
    }
