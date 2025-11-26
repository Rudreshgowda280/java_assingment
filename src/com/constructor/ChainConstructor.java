package com.constructor;

public class ChainConstructor {
    public static void main(String[] args) {
    School s1=new School(10,"ramu");
    s1.display();
    School s2=new School(10,'A');
    s2.display();
    School s3=new School("ramu",10,23,"7th");
    s3.display();
    School s4=new School();



    }
}


class School{

    public int id;
    public String name;
    public char grade;
    public String std;
    public int age;


    public School()
    {
        System.out.println("default constructor");
    }
    public School(int id,String name){
        this.id=id;
        this.name=name;
        System.out.println("two parametrized constructor");
    }

    public School(int id,char grade){
        this.id=id;
        this.grade=grade;
        System.out.println("chain link parameterized constructor");
    }
  public School(String name,int id,int age,String std){
        this(id, name);
        this.age=age;
        this.std=std;

      System.out.println("three parameterized constructor");
  }

  public void display()
  {
      System.out.println(id+" "+name);
      System.out.println(id+" "+grade);
      System.out.println(name+" "+id+" "+age+" "+std);
  }

}

