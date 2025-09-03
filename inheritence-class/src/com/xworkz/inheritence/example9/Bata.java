package com.xworkz.inheritence.example9;

public class Bata extends Brand{
    //constarctor
    public Bata(){
        System.out.println("Bata details is invoked");

    }
    @Override
    public void company(){
        System.out.println("provide sleeper and shoes ");
    }
}
