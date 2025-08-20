package com.xworkz.rod.rodrun;

import com.xworkz.rod.Rod;

public class RodRunner {
    public static void main(String[] args) {
        Rod rod = new Rod();
        rod.setRodId(1);
        rod.setRodLength(10);
        rod.setRodWeigth("10kg");
        rod.setRodPrice(100);
        System.out.println("the rod id is "+rod.getRodId());
        System.out.println("the rod length is "+rod.getRodLength());
        System.out.println("the rod weigtht is "+rod.getRodWeigth());
        System.out.println("the rod price is "+rod.getRodPrice());
    }
}