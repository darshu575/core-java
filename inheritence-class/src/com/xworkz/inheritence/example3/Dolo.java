package com.xworkz.inheritence.example3;

public class Dolo extends Medicine {
    public Dolo(){
        System.out.println("Dolo details is invoked");

    }
    @Override
    public void forTreatment(){
        System.out.println("using for fiver");
    }
}
