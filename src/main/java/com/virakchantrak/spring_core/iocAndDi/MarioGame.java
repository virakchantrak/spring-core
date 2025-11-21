package com.virakchantrak.spring_core.iocAndDi;

//@Component
public class MarioGame implements Game{

    @Override
    public void moveUp() {
        System.out.println("Go Jump");
    }

    @Override
    public void moveDown() {
        System.out.println("Go sit");
    }

    @Override
    public void moveRight() {
        System.out.println("Go forward");
    }

    @Override
    public void moveLeft() {
        System.out.println("Go back");
    }
}
