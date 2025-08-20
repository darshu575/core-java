package com.xworks.bankaccount.user;

import com.xworks.bankaccount.accountDetails.AccountDetails;
import com.xworks.bankaccount.validation.BankValidation;

public class AdultAccount {
    AccountDetails accountDetails;
    BankValidation bankValidation;
    public boolean createAdultAccount(AccountDetails details){
        boolean isAdultAccountValid=false;

        if(details.getAge()>=18){

            isAdultAccountValid=true;
        }
        else {

        }

        return isAdultAccountValid;
    }
}
