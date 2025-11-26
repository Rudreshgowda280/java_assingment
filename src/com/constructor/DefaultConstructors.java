package com.constructor;

public class DefaultConstructors {
    public static void main(String[] args) {
        A a=new A();  // default constructor
        System.out.println(a.id);//0
        System.out.println(a.name);//null


    }
}

class A{
int id;
String name;
}
