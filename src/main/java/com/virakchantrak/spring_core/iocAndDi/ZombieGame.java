package com.virakchantrak.spring_core.iocAndDi;

//@Component
public class ZombieGame implements Game {

    @Override
    public void moveUp() {
        System.out.println("Go up");
    }

    @Override
    public void moveDown() {
        System.out.println("Go down");
    }

    @Override
    public void moveRight() {
        System.out.println("Go right");
    }

    @Override
    public void moveLeft() {
        System.out.println("Go left");
    }
}
