package com.constructor;

public class NoArgsConstructor {
    public static void main(String[] args) {
        B b=new B();

    }
}

class B{

    public B()  // NO args constructor
    {
        System.out.println("No-args Constructor");
    }
}
