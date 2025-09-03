package com.xworkz.inheritence.example15;

public class WebRunner {
    public static void main(String[] args) {
        System.out.println("main started");
        WebBrowser webBrowser=new FireFox();
        webBrowser.serchEngin();
        System.out.println("main ended");
    }
}
