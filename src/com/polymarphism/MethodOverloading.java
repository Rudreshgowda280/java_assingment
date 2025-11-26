package com.polymarphism;

public class MethodOverloading {
    public static void main(String[] args) {

        Calculator c=new Calculator();
        System.out.println(c.add(2,5));
        System.out.println(c.add(2,4,6));
        System.out.println(c.add(5.3,6));
        System.out.println(c.add(10,3.4));

    }
}


class Calculator
{
    public int add(int a,int b)
    {
        return  a+b;
    }

    public int add(int a,int b,int c)
    {
        return a+b+c;
    }

    public double add(double a,double b)
    {
        return a+b;
    }

    public double add(int a, double b)
    {
        return a+b;
    }
}

