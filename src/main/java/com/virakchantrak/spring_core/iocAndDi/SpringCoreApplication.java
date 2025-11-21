package com.virakchantrak.spring_core.iocAndDi;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class SpringCoreApplication {

	public static void main(String[] args) {

//        ZombieGame zombieGame = new ZombieGame();
//        MarioGame marioGame = new MarioGame();
//        GameRunner gameRunner = new GameRunner(zombieGame, marioGame);

        // Zombie
//        System.out.println("Zombie game");
//        gameRunner.zMoveUp();
//        gameRunner.zMoveDown();
//        gameRunner.zMoveRight();
//        gameRunner.zMoveLeft();
//
//        System.out.println("=================");

        // Mario
//        System.out.println("Mario game");
//        gameRunner.mMoveUp();
//        gameRunner.mMoveDown();
//        gameRunner.mMoveRight();
//        gameRunner.mMoveRight();

        AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(Config.class);

        GameRunner gameRunner = context.getBean(GameRunner.class);
        gameRunner.zMoveUp();
        gameRunner.mMoveUp();

        context.close();
	}

}
