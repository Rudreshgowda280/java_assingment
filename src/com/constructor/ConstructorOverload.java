package com.constructor;

public class ConstructorOverload {
    public static void main(String[] args) {
        Std s = new Std(1,"AKASH");
        Std s1 = new Std(2,"rudresh");
        System.out.println(s.id + " "+s.name);
        System.out.println(s1.id +" "+s1.name);


    }
}

class Std{

    int id;
    String name;

    public Std(){
        id=1;
        name="Mohan";
    }

    public Std(int id,String name){
        this.id =id;
        this.name=name;

}
}

