package com.xworks.bankaccount.user;

import com.xworks.bankaccount.accountDetails.AccountDetails;
import com.xworks.bankaccount.validation.BankValidation;

public class ChildAccount {

    AccountDetails accountDetails;
    BankValidation bankValidation;
    public boolean createChildAccount(AccountDetails details){
        boolean isChildAccount=false;

        if(details.getAge()<18){
            isChildAccount=true;

        }

        return isChildAccount;
    }

}
