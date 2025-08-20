package com.xworkz.user.runner;

import com.xworkz.user.userdetails.UserDetails;
import com.xworkz.user.validation.PlayStoreValidation;

public class PlayStoreRun {

    public static void main(String[] args) {

        UserDetails userDetails=new UserDetails();

        userDetails.setFirstName("darshu");
        userDetails.setMidName("darshu");
        userDetails.setLastname("O");
        userDetails.setSureName("darshuDarshu");
        userDetails.setAge(78);
        userDetails.setDob("12-2-2002");
        userDetails.setGamil("darshu@gmail.com");
        userDetails.setPwd("darshu@9019");
        userDetails.setCnfpwd("darshu@9019");
        userDetails.setPhoneNumer(9019828925L);
        userDetails.setMotherName("geetha");
        userDetails.setFathername("onkari");
        userDetails.setOtp(9019);

        userDetails.setHeight("150cm");
        userDetails.setWeight(56);

        PlayStoreValidation validation=new PlayStoreValidation();
        boolean result=validation.addUser(userDetails);
        if (result) {
            //    validation.getInfo();


            validation.updateDetails(23);
            validation.getInfo();
        }

    }
}
