package com.xworkz.passportseva.seva;

import com.xworkz.passportseva.user.PassportUser;

public class PassPortSeva {
    PassportUser passportUser;
    public boolean creatPassPortUser(PassportUser passportUser){

        boolean iscpvValid=false;
        boolean ispassportValid=false;
        boolean isnameValid=false;
        boolean issurNameValoid=false;
        boolean isemailValid=false;
        boolean isaddressValid=false;
        boolean isdobValid=false;
        boolean ispwdValid=false;
        boolean isconfpwdValid=false;
        boolean ishintqution=false;
        boolean ishintanswerValid=false;
        boolean isuserValid=false;

        if (passportUser.getCpvlocation()!=null){
            iscpvValid=true;
        }
        else {
            System.out.println("Not valid");
        }
        if (passportUser.getPassportOffice()!=null){

            ispassportValid=true;

        }
        else {
            System.out.println("not valid");
        }
        if (passportUser.getName()!=null){
            isnameValid=true;
        }
        else {
            System.out.println("not valid");
        }
       if (passportUser.getSurName()!=null){
           issurNameValoid=true;
       }
       else {
           System.out.println("not valid");
       }
       if (passportUser.getEmailId()!=null)
       {
           isemailValid=true;
       }
       else {
           System.out.println("not valid");

       }
       if (passportUser.getAddress()!=null){
           isaddressValid=true;
       }
       else {
           System.out.println("nlt valid");
       }
       if (passportUser.getDob()!=null){
           isdobValid=true;

       }
       else {
           System.out.println("notvalid");

       }
       if (passportUser.getPwd()!=null){
           ispwdValid=true;

       }
       else {
           System.out.println("not valid");

       }
       if (passportUser.getConfPwd()!=null){
           isconfpwdValid=true;

       }
       else {
           System.out.println("not valid");

       }
       if (passportUser.getHintAnwer()!=null){
           ishintqution=true;
       }
       else {
           System.out.println("not valid");

       }
       if (passportUser.getHintAnwer()!=null){
           ishintanswerValid=true;
       }
       else {
           System.out.println("not valid");
       }
       if (iscpvValid && isdobValid && isnameValid && isaddressValid && isemailValid && ispwdValid && isconfpwdValid && issurNameValoid && ishintqution && ishintanswerValid){
           isuserValid=true;
           System.out.println("All fields are validated");
       }
       return isuserValid;



    }
    public void getPassPortInfo(PassportUser passportUser){
        System.out.println("the location is"+passportUser.getCpvlocation());
        System.out.println("the office is"+passportUser.getPassportOffice());
        System.out.println("the address is"+passportUser.getAddress());
        System.out.println("the name is"+passportUser.getName());
        System.out.println("the surename is"+passportUser.getSurName());
        System.out.println("the emal is"+passportUser.getEmailId());
        System.out.println("the dob is "+passportUser.getDob());
        System.out.println("the pswd is"+passportUser.getPwd());
        System.out.println(":the conferm pswd is"+passportUser.getConfPwd());
        System.out.println("the hintqution"+passportUser.getHintQution());
        System.out.println("the hintanswer is"+passportUser.getHintAnwer());

    }
}
