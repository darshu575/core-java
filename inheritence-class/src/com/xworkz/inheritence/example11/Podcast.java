package com.xworkz.inheritence.example11;

public class Podcast extends Show{
    public Podcast(){
        System.out.println("podcast details is invoked");
    }
    @Override
    public void media(){
        System.out.println("show name is podcast");
    }
}
