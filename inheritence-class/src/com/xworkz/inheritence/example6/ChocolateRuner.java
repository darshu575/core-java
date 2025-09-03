package com.xworkz.inheritence.example6;

public class ChocolateRuner {
    public static void main(String[] args) {
        System.out.println("main stared");
        Chacolate chacolate=new DairyMilk();
        chacolate.flavor();
        System.out.println("main ended");
    }
}
