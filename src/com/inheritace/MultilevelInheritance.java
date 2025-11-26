package com.inheritace;

public class MultilevelInheritance {
    public static void main(String[] args) {

        Puppy p = new Puppy();
        p.eat();  //Animal
        p.sound(); //Dog
        p.Weep();  //Puppy
    }
}

class Animal
{
    public void eat()
    {
        System.out.println("animal eats food");
    }
}
class Dog extends Animal
{
    public void sound()
    {
        System.out.println("dog bark");
    }
}

class Puppy extends Dog {
    public void Weep() {
        System.out.println("puppy weeps");
    }
}

