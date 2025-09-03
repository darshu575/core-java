package com.xworkz.inheritence.example15;

public class FireFox extends WebBrowser{
    public FireFox(){
        System.out.println("firefox details is invoked");

    }
    @Override
    public void serchEngin(){
        System.out.println("firefox is serchengin");
    }
}
