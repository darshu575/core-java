package com.xworkz.inheritence.ex28;

public class InstrumentRunner {
    public static void main(String[] args) {
        System.out.println("main started");
        Instrument instrument=new Guiter();
        instrument.mosicItem();
        System.out.println("main ended");
    }
}
