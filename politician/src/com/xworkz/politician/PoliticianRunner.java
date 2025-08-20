package com.xworkz.politician;

import com.xworkz.politician.run.Politician;

public class PoliticianRunner {
    public static void main(String[] args) {
        System.out.println("Main stated");
        Politician politician =new Politician();
        politician.setPoliticianId(10);
        politician.setPoliticianName("darshu");
        politician.getPoliticianInfo();


        System.out.println("main ended");

    }
}
