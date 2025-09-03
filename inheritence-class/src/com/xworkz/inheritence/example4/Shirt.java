package com.xworkz.inheritence.example4;

public class Shirt extends Cloth {
    public Shirt(){
        System.out.println("shirt details is invoked");

    }
    @Override
    public void forCleaning(){
        System.out.println("boys using shirt");
    }
}
