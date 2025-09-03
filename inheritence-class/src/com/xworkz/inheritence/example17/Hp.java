package com.xworkz.inheritence.example17;

public class Hp extends Laptop{
    public Hp(){
        System.out.println("hp details is invoked");

    }
    @Override
    public void eletranicDevice(){
        System.out.println("hp is a laptop brand");
    }
}
