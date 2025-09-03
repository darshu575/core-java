package com.xworkz.inheritence.example3;

public class MedicianRunner {
    public static void main(String[] args) {
        System.out.println("main started");
        Medicine medicine=new Dolo();
        medicine.forTreatment();
        System.out.println("main ended");
    }
}
