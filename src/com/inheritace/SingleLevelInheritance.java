package com.inheritace;

public class SingleLevelInheritance {
    public static void main(String[] args) {
        Child c1=new Child();
        System.out.println("land :"+c1.land);//parent class
        System.out.println("car :"+c1.car);//parent class
        System.out.println("bike :"+c1.bike);//child class
    }
}

class Parent
{
    String land="4 acer";
    String car="i20";
}

class Child extends Parent
{
    String bike="ns200";
}

