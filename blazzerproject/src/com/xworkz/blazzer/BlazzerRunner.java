package com.xworkz.blazzer;

public class BlazzerRunner {
    public static void main(String[] args) {
        System.out.println("Main Started");

        Blazzer blazzerOne = new Blazzer(1, "Raymond", "M", "Black", 3999.99, true);
        blazzerOne.getBlazzerInfo();
        System.out.println();

        Blazzer blazzerTwo = new Blazzer(2, "Arrow", "L", "Navy Blue", 3599.50, true);
        blazzerTwo.getBlazzerInfo();
        System.out.println();

        Blazzer blazzerThree = new Blazzer(3, "Peter England", "XL", "Gray", 2999.00, true);
        blazzerThree.getBlazzerInfo();
        System.out.println();

    }
}