package com.xworkz.inheritence.ex27;

public class DoctorRunner {
    public static void main(String[] args) {
        System.out.println("main started");
        Doctor doctor=new Surgeon();
        doctor.preventIllness();
        System.out.println("main ended");
    }
}
