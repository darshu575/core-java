package com.xworkz.inheritence.example4;

public class ClothRunner {
    public static void main(String[] args) {
        System.out.println("main started");
        Cloth cloth=new Shirt();
        cloth.forCleaning();
        System.out.println("main ended");
    }
}
