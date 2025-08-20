package com.xworkz.passportseva.Run;

import com.xworkz.passportseva.seva.PassPortSeva;
import com.xworkz.passportseva.user.PassportUser;

import javax.swing.plaf.synth.SynthOptionPaneUI;
import java.sql.SQLOutput;

public class PassPortRunner {
    public static void main(String[] args) {
        PassportUser passportUser=new PassportUser();
                passportUser.setCpvlocation("benglure");
                passportUser.setPassportOffice("yes");
                passportUser.setAddress("vijayanagar");
                passportUser.setName("darshan");
                passportUser.setSurName("darshu");
                passportUser.setEmailId("darshan@gmail.com");
                passportUser.setDob("12-12-2002");
                passportUser.setPwd("darshu@9019");
                passportUser.setConfPwd("darshan@9019");
                passportUser.setHintQution("i love you");
                passportUser.setHintAnwer("i love you 2");

        PassPortSeva passPortSeva=new PassPortSeva();
       boolean result= passPortSeva.creatPassPortUser(passportUser);
        if (result) {
            passPortSeva.getPassPortInfo(passportUser);

        }


    }
}
