package com.example;

public class Student {
    private String name;
    private int phone;
    private String address;

    public Student() {
        IO.println("0 arg constructor");
    }

    public Student(String name, int phone, String address) {
        this.name = name;
        this.phone = phone;
        this.address = address;
        IO.println("3 args cons...");
    }

    public String getName() {
        IO.println("Getter Name");
        return name;
    }

    public void setName(String name) {
        IO.println("Setter Name");
        this.name = name;
    }

    public int getPhone() {
        IO.println("Getter Phone");
        return phone;
    }

    public void setPhone(int phone) {
        IO.println("Setter phone");
        this.phone = phone;
    }

    public String getAddress() {
        IO.println("Getter Address");
        return address;
    }

    public void setAddress(String address) {
        IO.println("Setter Address");
        this.address = address;
    }

    @Override
    public String toString() {
        return "Student{" +
                "name='" + name + '\'' +
                ", phone=" + phone +
                ", address='" + address + '\'' +
                '}';
    }
}
