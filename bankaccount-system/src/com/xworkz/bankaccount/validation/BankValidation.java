package com.xworkz.bankaccount.validation;

import com.xworkz.bankaccount.Accountdetails.AdultAccountRegister;
import com.xworkz.bankaccount.Accountdetails.ChildAccountRegister;

public class BankValidation {
    ChildAccountRegister childAccountRegister;
    AdultAccountRegister adultAccountRegister;
    public boolean childDatailValidation(ChildAccountRegister child){
     boolean isFirstNameValid=false;
     boolean isLastNameValid=false;
     boolean isAgeValid=false;
     boolean isDobValid=false;
     boolean isAddarValid=false;
     boolean isNumberValid=false;
     boolean isChildValid=false;
        if (child.getFirstName()!=null){
          isFirstNameValid=true;

        }
        else {
            System.out.println("not valid");
        }
        if (child.getLastName()!=null){
            isLastNameValid=true;

        }
        else {
            System.out.println("not valid");
        }

        if (child.getDob()!=null){
            isDobValid=true;

        }
        else {
            System.out.println("not valid");
        }
        if (child.getAddarNumber()!=0){
            isAddarValid=true;
        }
        else {
            System.out.println("not valid");
        }
        if (child.getParentPhoneNumber()!=0 ){
            isNumberValid=true;
        }
        else {
            System.out.println("not valid");
        }
        if (isFirstNameValid && isLastNameValid && isDobValid  && isAddarValid && isNumberValid){
            isChildValid=true;
            System.out.println("childregister is Valid");
        }
        else {
            System.out.println("childRegister not valid");
        }
        return isChildValid;

    }
    public boolean audultDaetailValidation(AdultAccountRegister adult){
        boolean isFirstNameValid=false;
        boolean isLastNameValid=false;
        boolean isAgeValid=false;
        boolean isDobValid=false;
        boolean isAddarValid=false;
        boolean isNumberValid=false;
        boolean isAdultValid=false;
        if (adult.getFirstName()!=null){
            isFirstNameValid=true;

        }
        else {
            System.out.println("not valid");
        }
        if (adult.getLastName()!=null){
            isLastNameValid=true;

        }
        else {
            System.out.println("not valid");
        }


        if (adult.getDob()!=null){
            isDobValid=true;

        }
        else {
            System.out.println("not valid");
        }
        if (adult.getAddarNumber()!=0){
            isAddarValid=true;
        }
        else {
            System.out.println("not valid");
        }
        if (adult.getPhoneNumber()!=0 ){
            isNumberValid=true;
        }
        else {
            System.out.println("not valid");
        }
        if (isFirstNameValid && isLastNameValid && isDobValid && isAddarValid && isNumberValid){
            isAdultValid=true;
            System.out.println("adultRegister is Valid");
        }
        else {
            System.out.println("adultRegister not valid");
        }
        return isAdultValid;



    }
}
