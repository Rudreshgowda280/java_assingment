package com.bacicjava;
// Pass by Reference using NON-PRIMITIVE (Array)


public class Array {

    public static void main(String[] args) {
        int[] numbers = {10, 20};

        System.out.println("Before: " + numbers[0]);

        changeArray(numbers);   // passing array

        System.out.println("After: " + numbers[0]);
    }

    public static void changeArray(int[] arr) {
        arr[0] = 99;     // modifying array element
    }
}

