package com.xworkz.google.run;

import com.xworkz.google.register.GoogleRegister;
import com.xworkz.google.user.GoogleUser;

public class GoogleRunner {
    public static void main(String[] args) {
        GoogleUser googleUser =new GoogleUser();
                   googleUser.setFirstName(null);

        System.out.println(googleUser.getFirstName());   ;
                   googleUser.setLastName("O");
                   googleUser.setGender("Male");
                   googleUser.setAge(0);
                   googleUser.setCreateEmial("darshandarshu@gamil.com");
                   googleUser.setPhonNumber(9019828925l);
                   googleUser.setPwd("Darshu@9019");
                   googleUser.setConfpwd("Darshu@9019");


        GoogleRegister googleRegister=new GoogleRegister();
               boolean result=        googleRegister.createGoogleUser(googleUser);
                if (result) {
                    googleRegister.getinfo(googleUser);
                }

    }
}
