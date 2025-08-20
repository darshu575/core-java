package com.xworkz.google.register;

import com.xworkz.google.user.GoogleUser;

public class GoogleRegister {
    GoogleUser googleUser;
    public boolean createGoogleUser(GoogleUser user) {

        boolean isfiestnameValid = false;
        boolean islastNameValid = false;
        boolean isphoneNumberValid = false;
        boolean isGenderValid = false;
        boolean isCreatEmailValid = false;
        boolean isPwdValid = false;
        boolean isconfPwdValid = false;
        boolean isageValid = false;
        boolean isUserValid = false;


        if (user.getFirstName() != null) {
            isfiestnameValid = true;
        } else {
            System.out.println("Not Valid");
        }
        if (user.getLastName() != null) {
            islastNameValid = true;
        } else {
            System.out.println("Not Valid");
        }
        if (user.getPhonNumber() != 0) {
            isphoneNumberValid = true;
        } else {
            System.out.println("Not Valid");
        }
        if (user.getCreateEmial() != null) {
            isCreatEmailValid = true;
        } else {
            System.out.println("Not Valid");
        }
        if (user.getGender() != null) {
            isGenderValid = true;
        } else {
            System.out.println("Not Valid");
        }
        if (user.getAge() >= 18) {
            isageValid = true;
        } else {
            System.out.println("not");
        }
        if (user.getPwd() != null) {
            isPwdValid = true;
        } else {
            System.out.println("Not Valid");
        }
        if (user.getConfpwd() != null) {
            isconfPwdValid = true;

        } else {
            System.out.println("Not Valid");
        }
        if (isfiestnameValid && islastNameValid && isGenderValid && isphoneNumberValid && isCreatEmailValid && isPwdValid && isconfPwdValid && isageValid) {
            isUserValid = true;
            System.out.println("validation complete");
        }
        return isUserValid;
    }
       public void getinfo(GoogleUser googleUser){
            System.out.println("first name "+googleUser.getFirstName());
            System.out.println("last name "+googleUser.getLastName());
            System.out.println("emil is "+googleUser.getCreateEmial());
            System.out.println("Gender is "+googleUser.getGender());
            System.out.println("phoneNumber "+googleUser.getPhonNumber());
            System.out.println("Pwd is  "+googleUser.getPwd());
            System.out.println("confPwd  "+googleUser.getConfpwd());
        }
    }




