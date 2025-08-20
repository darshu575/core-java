package com.xworkz.user.userdetails;

import java.util.Optional;

public class UserDetails {
    private String firstName;
    private String midName;
    private String lastname;
    private String sureName;
    private int age;
    private String dob;
    private long phoneNumer;
    private String gamil;
    private String pwd;
    private String cnfpwd;
    private String height;
    private int weight;
    private  String motherName;
    private String fathername;
    private int otp;

    public String getFirstName(){
        return firstName;
    }
    public void setFirstName(String firstName){
        this.firstName=firstName;
    }
    public String getMidName(){
        return midName;
    }
    public void setMidName(String midName){
        this.midName=midName;
    }
    public String getLastname(){
        return lastname;
    }
    public void setLastname(String lastname){
        this.lastname=lastname;
    }
    public String getSureName(){
        return sureName;
    }
    public void setSureName(String lastname){
        this.lastname=lastname;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getDob() {
        return dob;
    }
    public void setDob(String dob){
        this.dob=dob;

    }
    public String getGamil(){
        return gamil;
    }
    public void setGamil(String gamil){
        this.gamil=gamil;
    }
    public long getPhoneNumer() {
        return phoneNumer;
    }

    public void setPhoneNumer(long phoneNumer) {
        this.phoneNumer = phoneNumer;
    }

    public String getPwd() {
        return pwd;
    }

    public void setPwd(String pwd) {
        this.pwd = pwd;
    }

    public String getCnfpwd() {
        return cnfpwd;
    }

    public void setCnfpwd(String cnfpwd) {
        this.cnfpwd = cnfpwd;
    }

    public int getOtp() {
        return otp;
    }

    public void setOtp(int otp) {
        this.otp=otp;
    }

    public String getHeight() {
        return height;
    }

    public void setHeight(String height) {
        this.height = height;
    }

    public String getFathername() {
        return fathername;
    }

    public void setFathername(String fathername) {
        this.fathername = fathername;
    }

    public String getMotherName() {
        return motherName;
    }

    public void setMotherName(String motherName) {
        this.motherName = motherName;
    }

    public int getWeight() {
        return weight;
    }

    public void setWeight(int weight) {
        this.weight = weight;
    }
}
