package com.xworkz.bankaccount.Runner;

import com.xworkz.bankaccount.Accountdetails.AdultAccountRegister;
import com.xworkz.bankaccount.Accountdetails.ChildAccountRegister;
import com.xworkz.bankaccount.validation.BankValidation;

public class BankRunner {
    public static void main(String[] args) {
        BankValidation bankValidation1 = new BankValidation();
        ChildAccountRegister childAccountRegister=new ChildAccountRegister();
                             childAccountRegister.setFirstName("darshan");
                             childAccountRegister.setLastName("O");
                             childAccountRegister.setAge(17);
                             childAccountRegister.setDob("12-2-2002");
                             childAccountRegister.setAddarNumber(91745252859L);
                             childAccountRegister.setParentPhoneNumber(9019828925L);

        BankValidation bankValidation=new BankValidation();

        bankValidation.childDatailValidation(childAccountRegister);
        System.out.println(childAccountRegister.getFirstName());
        System.out.println(childAccountRegister.getLastName());
        System.out.println(childAccountRegister.getAge());
        System.out.println(childAccountRegister.getDob());
        System.out.println(childAccountRegister.getAddarNumber());
        System.out.println(childAccountRegister.getParentPhoneNumber());
        AdultAccountRegister adultAccountRegister=new AdultAccountRegister();
                             adultAccountRegister.setFirstName("srujan");
                             adultAccountRegister.setLastName("O");
                             adultAccountRegister.setAge(23);
                            adultAccountRegister.setDob("12-3-2002");
                             adultAccountRegister.setAddarNumber(911745252859L);

                             adultAccountRegister.setPhoneNumber(9483752304L);




            bankValidation1.audultDaetailValidation(adultAccountRegister);

            System.out.println(adultAccountRegister.getFirstName());
            System.out.println(adultAccountRegister.getLastName());
            System.out.println(adultAccountRegister.getAge());
            System.out.println(adultAccountRegister.getDob());
            System.out.println(adultAccountRegister.getAddarNumber());
            System.out.println(adultAccountRegister.getPhoneNumber());




        }
    }


