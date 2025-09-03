package com.xworkz.inheritence.example1;

public class PlasticRunner {
    public static void main(String[] args) {
        System.out.println("main started");
        Plastic plastic=new Bottle();
        plastic.forPackaging();
        System.out.println("main ended");
    }
}
