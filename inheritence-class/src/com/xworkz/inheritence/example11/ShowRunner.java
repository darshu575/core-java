package com.xworkz.inheritence.example11;

public class ShowRunner {
    public static void main(String[] args) {
        System.out.println("main started");
        Show show=new Podcast();
        show.media();
        System.out.println("main ended");
    }
}
