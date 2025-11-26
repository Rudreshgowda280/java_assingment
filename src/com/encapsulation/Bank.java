package com.encapsulation;

public class Bank {

    public static void main(String[] args) {

        BankDetails b= new BankDetails("rudresh",10000.00);
        b.setName("Rudresh gowda");
        System.out.println("name :"+b.getName()+" ,"+"balance :"+b.getBalance() );

    }
}

class BankDetails
{
    private String  name;
    private double balance;

    public BankDetails(String name,double balance)
    {
      this.name=name;
      this.balance=balance;
    }

    public String getName()
    {
        return name;
    }
    public void setName(String name)
    {
        this.name=name;
    }

    public double getBalance(){
        return balance;
    }

    public void setBalance(double balance)
    {
        this.balance=balance;
    }


}
