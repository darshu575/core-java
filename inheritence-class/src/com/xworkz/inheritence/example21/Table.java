package com.xworkz.inheritence.example21;

public class Table extends Furniture{
    public Table(){
        System.out.println("table details is invoked");

    }
    @Override
    public void itIsWood(){
        System.out.println("table is using for dinner ");
    }
}
