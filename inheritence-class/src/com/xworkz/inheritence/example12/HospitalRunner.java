package com.xworkz.inheritence.example12;

public class HospitalRunner {
    public static void main(String[] args) {
        System.out.println("main started");
        Hospital hospital=new Appolo();
        hospital.forTreatment();
        System.out.println("main ended");
    }
}
