package com.assingment;

public class QuestionNo3 {
    public static void main(String[] args) {

        Smartphone s = new Smartphone("Samsung", "Galaxy S22", 70000.00, 128, 50);
        s.showSmartphoneInfo();



    }
}

class Device
{
    public String brand;
    public String model;
    public double price;
    public Device(String brand,String model,double price)
    {
        this.brand=brand;
        this.model=model;
        this.price=price;

        System.out.println("parent device constructor called");
    }

    public void showDeviceInfo()
    {
        System.out.println("brand: "+brand);
        System.out.println("model: "+model);
        System.out.println("price: "+price);

    }
}

class Smartphone extends Device {

    int storage;
    int cameraMP;

    Smartphone(String brand, String model, double price, int storage, int cameraMP) {
        super(brand, model, price);
        this.storage = storage;
        this.cameraMP = cameraMP;
        System.out.println("Child Smartphone constructor called");
    }

    void showSmartphoneInfo() {
        showDeviceInfo();
        System.out.println("Storage : " + storage + "GB");
        System.out.println("Camera  : " + cameraMP + "MP");
    }
}
