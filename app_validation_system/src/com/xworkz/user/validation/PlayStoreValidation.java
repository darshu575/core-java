package com.xworkz.user.validation;

import com.xworkz.user.userdetails.UserDetails;

public class PlayStoreValidation {
    UserDetails userDetails;
    public boolean addUser(UserDetails userDetails){
        boolean isUserValid=false;

        userValidation uservalidation=new userValidation();
        boolean isAValidUser=uservalidation.validationUser(userDetails);
        if (isAValidUser){
            this.userDetails=userDetails;
            isUserValid=true;
        }
        return isUserValid;


    }
    public void getInfo(){
        System.out.println(userDetails.getFirstName());
        System.out.println(userDetails.getMidName());
        System.out.println(userDetails.getLastname());
        System.out.println(userDetails.getSureName());
        System.out.println(userDetails.getGamil());
        System.out.println(userDetails.getPwd());
        System.out.println(userDetails.getCnfpwd());
        System.out.println(userDetails.getPhoneNumer());
        System.out.println(userDetails.getHeight());
        System.out.println(userDetails.getWeight());
        System.out.println(userDetails.getFathername());
        System.out.println(userDetails.getMotherName());
        System.out.println(userDetails.getOtp());
        System.out.println(userDetails.getAge());
        System.out.println(userDetails.getDob());

    }
    public boolean updateDetails(int age){
        boolean isAgeUpdate=false;
        if (age <100){
            userDetails.setAge(age);
            isAgeUpdate=true;
        }
        return isAgeUpdate;
    }

}
