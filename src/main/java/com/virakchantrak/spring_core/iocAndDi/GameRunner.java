package com.virakchantrak.spring_core.iocAndDi;

//@Component
public class GameRunner {
    private final ZombieGame zombieGame;
    private final MarioGame marioGame;

    public GameRunner(ZombieGame zombieGame, MarioGame marioGame) {
        this.zombieGame = zombieGame;
        this.marioGame = marioGame;
    }

    // Zombie
    public void zMoveUp() {
        zombieGame.moveUp();
    }

    public void zMoveDown() {
        zombieGame.moveDown();
    }

    public void zMoveRight() {
        zombieGame.moveRight();
    }

    public void zMoveLeft() {
        zombieGame.moveLeft();
    }

    // Mario
    public void mMoveUp() {
        marioGame.moveUp();
    }

    public void mMoveDown() {
        marioGame.moveDown();
    }

    public void mMoveRight() {
        marioGame.moveRight();
    }

    public void mMoveLeft() {
        marioGame.moveLeft();
    }
}
