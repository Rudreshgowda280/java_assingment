package com.constructor;

public class ParameterConstructor {
    public static void main(String[] args) {

        Student s1=new Student(1,"rudresh","7th");
        s1.display();
        Student s2=new Student(2,"gowda","7th");
        s2.display();

    }
}


class Student
{
    public int id;
    public String name;
    public String std;

    public Student(int i,String n,String s)
            // parameterized constructors
    {
        id=i;
        name=n;
        std=s;
    }

    public void display()
    {
        System.out.println("student details");
        System.out.println("id :"+id);
        System.out.println("name :"+name);
        System.out.println("std :"+std);

    }


}
