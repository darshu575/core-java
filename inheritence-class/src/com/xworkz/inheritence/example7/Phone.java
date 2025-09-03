package com.xworkz.inheritence.example7;

public class Phone extends Device {
    public Phone(){
        System.out.println("Phone details is invoked");
    }
    @Override
    public void technalogy(){
        System.out.println("comunication device");
    }
}


