package com.xworkz.bankaccount.Accountdetails;

public class ChildAccountRegister {
    private String firstName;
    private String lastName;
    private int age;
    private String dob;
    private long addarNumber;
    private long parentPhoneNumber;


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

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getDob() {
        return dob;
    }

    public void setDob(String dob) {
        this.dob = dob;
    }

    public long getAddarNumber() {
        return addarNumber;
    }

    public void setAddarNumber(long addarNumber) {
        this.addarNumber = addarNumber;
    }

    public long getParentPhoneNumber() {
        return parentPhoneNumber;
    }

    public void setParentPhoneNumber(long phoneNumber) {
        this.parentPhoneNumber = phoneNumber;
    }
}
