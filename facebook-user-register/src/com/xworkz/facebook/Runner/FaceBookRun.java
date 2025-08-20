package com.xworkz.facebook.Runner;

import com.xworkz.facebook.register.FaceBookRegister;
import com.xworkz.facebook.user.FaceBookUser;

public class FaceBookRun {
    public static void main(String[] args) {
        FaceBookUser faceBookUser =new FaceBookUser();

        faceBookUser.setFirstName("Darshan");
        faceBookUser.setLastName("o");
        faceBookUser.setSureName("darshandarshu");
        faceBookUser.setDob("12-12-2002");
        faceBookUser.setGender("male");
        faceBookUser.setPhoneNumber(9019828925L);
        faceBookUser.setPwd("darshu@9019");
        faceBookUser.setConfpwd("darshan@9019");

        FaceBookRegister faceBookRegister=new FaceBookRegister();
        faceBookRegister.createFaceBookUser(faceBookUser);

    System.out.println("" + faceBookUser.getFirstName());
    System.out.println("" + faceBookUser.getLastName());
    System.out.println("" + faceBookUser.getSureName());
    System.out.println(faceBookUser.getDob());
    System.out.println(faceBookUser.getGender());
    System.out.println(faceBookUser.getPhoneNumber());
    System.out.println(faceBookUser.getPwd());
    System.out.println(faceBookUser.getConfpwd());




    }
}
