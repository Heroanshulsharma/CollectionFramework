package com.map;

import java.lang.ref.WeakReference;

public class GarbageCollection {

    public static void main(String[] args) throws InterruptedException {
        Phone p = new Phone("Apple", "16 pro max");
        System.out.println(p);

        WeakReference<Phone> weakPhone = new WeakReference<Phone>(new Phone("Apple", "16 pro max"));
        System.out.println(weakPhone.get());

        Thread.sleep(10000);

        System.gc();
        System.out.println(weakPhone.get());
        System.out.println(p);

    }


}


class  Phone {
    private String model;
    private String brand;

    public String model() {
        return model;
    }

    public Phone setModel(String model) {
        this.model = model;
        return this;
    }

    public String brand() {
        return brand;
    }

    public Phone setBrand(String brand) {
        this.brand = brand;
        return this;
    }

    public Phone(String model, String brand) {
        this.model = model;
        this.brand = brand;
    }

    @Override
    public String toString() {
        return "Map.Phone{" +
                "model='" + model + '\'' +
                ", brand='" + brand + '\'' +
                '}';
    }
}
