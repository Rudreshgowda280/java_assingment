package com.bacicjava;

public class VoidMethod {

    public static void main(String[] args) {

        A a = new A();
        a.add(2,3);

    }
}

class A
{
    public void add(int a,int b)
    {
        System.out.println("addition of two numbers :"+ a+b);
    }

}
