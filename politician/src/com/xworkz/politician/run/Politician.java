package com.xworkz.politician.run;

public class Politician {
    int politicianId;
    public int getPoliticianId(){
        return politicianId;
    }
    public void setPoliticianId(int politicianId){
        this.politicianId=politicianId;
    }
    String politicianName;
    public String getPoliticianName(){
        return politicianName;
    }

    public void setPoliticianName(String politicianName) {
        this.politicianName = politicianName;
    }

    public  void getPoliticianInfo(){

    System.out.println("the politician name is"+politicianId);
    System.out.println("the name is "+politicianName);

    }
}
