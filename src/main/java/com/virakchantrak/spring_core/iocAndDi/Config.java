package com.virakchantrak.spring_core.iocAndDi;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
//@ComponentScan(basePackages = "com.virakchantrak.spring_core")
public class Config {

    @Bean
    public MarioGame marioGame() {
        return new MarioGame();
    }

    @Bean
    public ZombieGame zombieGame() {
        return new ZombieGame();
    }

    @Bean
    public GameRunner gameRunner(ZombieGame zombieGame, MarioGame marioGame) {
        return new GameRunner(zombieGame, marioGame);
    }
}
