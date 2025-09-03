package com.xworkz.inheritence.ex32;

public class SearchEngineRunner {
    public static void main(String[] args) {
        System.out.println("main started");
        SearchEngine searchEngine=new Google();
        searchEngine.getInformation();
        System.out.println("ended");
    }
}
