package com.bacicjava;
// write your own logics with methods and use different access modifier and return types
public class AcessModifier {

    public static void main(String[] args) {

        AcessModifier obj = new AcessModifier(); // Correct object creation

        System.out.println(obj.addNumbers(5, 3));     // public method
        System.out.println(obj.getMessage());         // private method (allowed inside class)
        obj.showResult(10);                           // protected method
    }

    // 1) PUBLIC method → returns int
    public int addNumbers(int a, int b) {
        return a + b;
    }

    // 2) PRIVATE method → returns String
    private String getMessage() {
        return "Hello from private method!";
    }

    // 3) PROTECTED method → returns void (prints result)
    protected void showResult(int num) {
        System.out.println("Number is: " + num);
    }
}
