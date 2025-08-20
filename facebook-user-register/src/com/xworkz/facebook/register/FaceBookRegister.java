package com.xworkz.facebook.register;

import com.xworkz.facebook.user.FaceBookUser;

import java.sql.SQLOutput;

public class FaceBookRegister {
    FaceBookUser faceBookUser;
    public boolean createFaceBookUser(FaceBookUser user){
        boolean isFirstnameValid=false;
        boolean isLastNameValid=false;
        boolean isSureNameValid=false;
        boolean isDobValid=false;
        boolean isGenderValid=false;
        boolean isPhoneNumber=false;
        boolean isPwdValid=false;
        boolean isconfmPwdValid=false;
        boolean ispawdconfpwdValid=false;
        boolean isUserValid=false;

        if (user.getFirstName()!=null){
            isFirstnameValid=true;

        }
        else {
            System.out.println("Not valid");

        }
        if (user.getLastName()!=null){
            isLastNameValid=true;

        }
        else {
            System.out.println("not valid");

        }
        if (user.getSureName()!=null){
            isSureNameValid=true;
        }
        else{
            System.out.println("not valid");
        }
        if (user.getDob()!=null){
            isDobValid=true;
        }
        else {
            System.out.println("not valid");
        }
        if (user.getGender()!=null){
            isGenderValid=true;
        }
        else {
            System.out.println("not valid");
        }
        if (user.getPhoneNumber()!=0){
            isPhoneNumber=true;
        }
        else {
            System.out.println("not valid");
        }
        if (user.getPwd()!=null){
            isPwdValid=true;
        }
        else {
            System.out.println("  Not valid");
        }
        if (user.getConfpwd()!=null){
            isconfmPwdValid=true;
       }
        else {
            System.out.println("not valid");
        }
        if (isPwdValid==isconfmPwdValid){

            ispawdconfpwdValid=true;
        }
        if (isFirstnameValid && isLastNameValid && isSureNameValid && isDobValid && isPhoneNumber && isGenderValid && isPwdValid && isconfmPwdValid){
            isUserValid=true;
            System.out.println("sussfually complate validation");
        }
    return isUserValid;
}



}
