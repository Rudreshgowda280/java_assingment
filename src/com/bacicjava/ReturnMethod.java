package com.bacicjava;

public class ReturnMethod {
    public static void main(String[] args) {
       Triangle t=new Triangle();
       float d=t.area(10,5);

        System.out.println(d);
    }
}

class Triangle
{
    public float area(int b,int h)
    {
        float find_area=0.5f*b*h;
        return find_area;
    }
}
