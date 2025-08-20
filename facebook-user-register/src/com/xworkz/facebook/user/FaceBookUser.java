package com.xworkz.facebook.user;

public class FaceBookUser {
    private String firstName;
    private String lastName;
    private String sureName;
    private String dob;
    private String gender;
    private long phoneNumber;
    private String pwd;
    private String confpwd;

    public String getFirstName(){
        return firstName;

    }
    public void setFirstName(String firstName){
        this.firstName=firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getSureName() {
        return sureName;
    }

    public void setSureName(String sureName) {
        this.sureName = sureName;
    }

    public String getDob() {
        return dob;
    }

    public void setDob(String dob) {
        this.dob = dob;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public long getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(long phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public String getPwd() {
        return pwd;
    }

    public void setPwd(String pwd) {
        this.pwd = pwd;
    }

    public String getConfpwd() {
        return confpwd;
    }

    public void setConfpwd(String confpwd) {
        this.confpwd = confpwd;
    }





}
