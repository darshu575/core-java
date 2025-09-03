package com.xworkz.inheritence.example25;

public class RatanTata extends BusinessMan{
    public RatanTata(){
        System.out.println("ratantata details is invoked");

    }
    @Override
    public void businessMans(){
        System.out.println("ratantata is a ceo of Tatagroup");
    }
}
