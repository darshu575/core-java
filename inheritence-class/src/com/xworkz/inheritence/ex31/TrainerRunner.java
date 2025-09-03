package com.xworkz.inheritence.ex31;

public class TrainerRunner {
    public static void main(String[] args) {
        System.out.println("main stared");
        Trainer trainer=new Dev();
        trainer.trainee();
        System.out.println("main ended");
    }
}
