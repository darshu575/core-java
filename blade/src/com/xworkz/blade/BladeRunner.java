package com.xworkz.blade;

public class BladeRunner {public static void main(String[] args) {
    System.out.println("Main Started");

    Blade bladeOne = new Blade();
    bladeOne.bladeId = 1;
    bladeOne.brandName = "Nike";
    bladeOne.bladeType = "Hockey";
    bladeOne.bladeMaterial = "Composite";
    bladeOne.bladePrice = 150.00;
    bladeOne.paymentMode = "Credit Card";
    bladeOne.getBladeInfo();
    System.out.println("");
    System.out.println("main ended");
}
}
