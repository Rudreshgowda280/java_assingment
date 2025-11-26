package com.assingment;


// 2) Take any example and use inheritance with two methods and override 3 methods
public class QuestionNo2 {

    public static void main(String[] args) {
        Manager m=new Manager();
        m.work();
        m.attendMeeting();
        m.getSalary();

        // own methods calls

        m.assignTask();
        m.approveLeave();


    }
}


class Employee
{
    public void work()
    {
        System.out.println("employee work");
    }

    public void attendMeeting()
    {
        System.out.println("employee attend the meeting");
    }

    public void getSalary()
    {
        System.out.println("employee get the salary");
    }
}

class Manager extends Employee
{
    @Override
    public void work() {
        System.out.println("manager manages the teams");
       // super.work();    // calls parent constructor
    }

    @Override
    public void attendMeeting() {
        System.out.println("manager leads the meeting ");
        //super.attendMeeting();
    }

    @Override
    public void getSalary() {
        System.out.println("manager give the higher salary");
        //super.getSalary();
    }

    // own methods

    public void assignTask() {
        System.out.println("Manager assigns tasks to employees");
    }

    public void approveLeave() {
        System.out.println("Manager approves leave requests");
    }
}
