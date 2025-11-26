package com.constructor;

public class UsingThisKeyword {
    public static void main(String[] args) {

        Employee e1=new Employee(1,"raju");
        e1.display();
        Employee e2=new Employee(2,"sanju");
        e2.display();

    }
}

class Employee{
    public int eid;
    public String ename;

    public Employee(int eid,String ename)
    {
        this.eid=eid;
        this.ename=ename;
    } // this keyword is used refer the current object address

    public void display()
    {
        System.out.println("Employee Details :");
        System.out.println("Eid :"+eid);
        System.out.println("Ename :"+ename);
    }
}
