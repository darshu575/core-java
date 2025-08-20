package com.xworkz.user.validation;

import com.xworkz.user.userdetails.UserDetails;

public class userValidation {
    UserDetails userDetails;
    public boolean validationUser(UserDetails user){

         boolean isFistNameValid=false;
         boolean isMidNamevalid=false;
         boolean isLastNameValid=false;
         boolean isAgeValid=false;
         boolean isDobValid=false;
         boolean isSureNameValid=false;
         boolean isGmailValid=false;
         boolean isnumberValid=false;
         boolean isPwdValid=false;
         boolean iscnfPwdValod=false;
         boolean isheightValid=false;
         boolean isWeightValid=false;
         boolean ismotherValid=false;
         boolean isFatherValid=false;
         boolean isotpValid=false;
         boolean isallValid=false;
        if (user.getFirstName()!=null && !user.getFirstName().isEmpty()){
            isFistNameValid=true;

        }
        else {
            System.out.println("not valid");
        }
        if (user.getMidName()!=null && !user.getMidName().isEmpty()){
            isMidNamevalid=true;
        }
        else {
            System.out.println("not valid");
        }
        if (user.getLastname()!=null && !user.getLastname().isEmpty()){
            isLastNameValid=true;
        }
        else {
            System.out.println("not valid");
        }
        if (user.getSureName()!=null && !user.getSureName().isEmpty()){
            isSureNameValid=true;
        }
        else {
            System.out.println("not valid");
        }
        if (user.getAge()!=0){
            isAgeValid=true;
        }
        else {
            System.out.println("not valid");
        }
        if (user.getDob()!=null && !user.getDob().isEmpty()){
            isDobValid=true;
        }
        else {
            System.out.println("not valid");
        }
        if(user.getGamil()!=null && !user.getGamil().isEmpty()){
            isGmailValid=true;
        }
        else {
            System.out.println("not valid");
        }
        if (user.getPwd()!=null && !user.getPwd().isEmpty()){
            isPwdValid=true;
        }
        else {
            System.out.println("not valid");
        }
        if (user.getCnfpwd()!=null && !user.getCnfpwd().isEmpty()){
            iscnfPwdValod=true;
        }
        else {
            System.out.println("not valid");
        }
        if (user.getHeight()!=null && !user.getHeight().isEmpty()){
            isheightValid=true;
        }
        else {
            System.out.println("not valid");
        }
        if (user.getWeight()!=0){
            isWeightValid=true;

        }else {
            System.out.println("not valid");
        }
        if (user.getMotherName()!=null && !user.getMotherName().isEmpty()){
            ismotherValid=true;
        }
        else {
            System.out.println("not valid");
        }
        if (user.getFathername()!=null && !user.getFathername().isEmpty()){
            isFatherValid=true;
        }
        else {
            System.out.println("not valid");
        }
        if (user.getOtp()!=0){
            isotpValid=true;
        }
        else {
            System.out.println("not valid");
        }
        if(user.getPhoneNumer()!=0){
            isnumberValid=true;
        }
        else {
            System.out.println("not valid");
        }
        if (isFatherValid && isMidNamevalid && isLastNameValid && isAgeValid && isDobValid && isGmailValid && isPwdValid && iscnfPwdValod && isWeightValid && isheightValid && isFatherValid && isnumberValid && ismotherValid && isotpValid){
            isallValid=true;
            System.out.println("all valid");
        }
        else {
            System.out.println("all not valid");
        }
        return isallValid;

    }
}
