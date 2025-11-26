package com.assingment;

public class QuestionNo4 {
    public static void main(String[] args) {

        SavingsAccount s = new SavingsAccount(
                "Rudresh gowda",
                9876543210L,
                50000.00,
                4.5,
                "Savings Account"
        );

        s.showSavingsDetails();
        s.showBankName();

    }
}


class BankAccount {

    final String bankName = "State Bank of India";   // final variable

    String accountHolder;
    long accountNumber;
    double balance;

    BankAccount(String accountHolder, long accountNumber, double balance) {
        this.accountHolder = accountHolder;
        this.accountNumber = accountNumber;
        this.balance = balance;
        System.out.println("Parent BankAccount constructor called");
    }

    // final method
    final void showBankName() {
        System.out.println("Bank Name: " + bankName);
    }

    void showAccountDetails() {
        System.out.println("Account Holder : " + accountHolder);
        System.out.println("Account Number : " + accountNumber);
        System.out.println("Balance        : " + balance);
    }
}


class SavingsAccount extends BankAccount {

    double interestRate;
    String accountType;

    SavingsAccount(String holder, long accNo, double bal, double interestRate, String accountType) {
        super(holder, accNo, bal);   // super chaining
        this.interestRate = interestRate;
        this.accountType = accountType;
        System.out.println("Child SavingsAccount constructor called");
    }

    void showSavingsDetails() {
        showAccountDetails();
        System.out.println("Interest Rate  : " + interestRate + "%");
        System.out.println("Account Type   : " + accountType);
    }


}



