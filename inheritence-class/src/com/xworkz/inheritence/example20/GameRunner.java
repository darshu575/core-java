package com.xworkz.inheritence.example20;

public class GameRunner {
    public static void main(String[] args) {
        System.out.println("main started");
        Game game=new Bgmi();
        game.gaming();
        System.out.println("main ended");
    }
}
