package com.xworkz.bank.runner;

import com.xworkz.bank.bankaccount.BankAccount;

public class BankRunner {
    public static void main(String[] args) {
        BankAccount darshuAccount=new BankAccount();
        darshuAccount.credit(20000.00);
        darshuAccount.getBalance();


        BankAccount friendAccount=new BankAccount();
        friendAccount.trasfer(friendAccount 2000.00);

        System.out.println("the available balance of darshuAccount"+darshuAccount.getBalance());
        System.out.println("the available balance of friendAccount"+friendAccount.getBalance());

    }
}
