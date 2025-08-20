package com.xworkz.rod.rodrunner;

import com.xworkz.rod.Rod;

public class RodRunner {
    public static void main(String[] args) {
        Rod rod=new Rod();
        rod.rodId=1;
        rod.rodLength=10;
        rod.rodWeigth="10kg";
        rod.rodPrice=100;
        System.out.println("the rod id is "+rod.rodId);
        System.out.println("the rod length is "+rod.rodLength);
        System.out.println("the rod weigtht is "+rod.rodWeigth);
        System.out.println("the rod price is "+rod.rodPrice);
    }
}
