package com.xworkz.google.user;

public class GoogleUser {
    private String firstName;
    private  String lastName;
    private long phonNumber;
    private String gender;
    private  int age;
    private  String createEmial;
    private  String pwd;
    private String confpwd;

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public long getPhonNumber() {
        return phonNumber;
    }

    public void setPhonNumber(long phonNumber) {
        this.phonNumber = phonNumber;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getCreateEmial() {
        return createEmial;
    }

    public void setCreateEmial(String createEmial) {
        this.createEmial = createEmial;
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
