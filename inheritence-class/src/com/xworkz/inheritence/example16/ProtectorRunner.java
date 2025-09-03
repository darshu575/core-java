package com.xworkz.inheritence.example16;

public class ProtectorRunner {
    public static void main(String[] args) {
        System.out.println("main started");
        Protector protector=new Soldier();
        protector.forSecurity();
        System.out.println("main ended");
    }
}
