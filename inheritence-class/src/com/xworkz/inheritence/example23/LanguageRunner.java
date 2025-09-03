package com.xworkz.inheritence.example23;

public class LanguageRunner {
    public static void main(String[] args) {
        System.out.println("main started");
        Language language=new Kannada();
        language.communicator();
        System.out.println("main ended");
    }
}
