package com.assingment;
// 1) 1)use constructor overloading, constructor channing
public class QuestionNo1 {
    public static void main(String[] args) {

        Student s=new Student();
        s.display();  //constructor
        Student s1=new Student("raju");
        s1.display();
        Student s2=new Student("ravi",23);
        s2.display();
        Student s3=new Student("ramu",18,"cse");
        s3.display();

    }
}

class Student {

    public String name;
    public int age;
    public String course;

    // Default constructor
    public Student() {
        this("Unknown", 18, "Not Assigned"); // calling 3-arg constructor (chaining)
        System.out.println("Default constructor called");
    }

    // Constructor with 1 argument
    public Student(String name) {
        this(name, 18, "Not Assigned"); // chaining to 3-arg constructor
        System.out.println("1-arg constructor called");
    }

    //Constructor with 2 arguments
    public Student(String name, int age) {
        this(name, age, "Not Assigned"); // chaining
        System.out.println("2-arg constructor called");
    }

    // Constructor with 3 arguments (base constructor)
    public Student(String name, int age, String course) {
        this.name = name;
        this.age = age;
        this.course = course;
        System.out.println("3-arg constructor called");
    }

    void display() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Course: " + course);
        System.out.println("-----------------------");
    }
}

