package com.constructor;

// 6.	Shallow Copy Constructor  and Deep Copy Constructor

class Address {
    String city;

    Address(String city) {
        this.city = city;
    }
}

class Student {
    String name;
    Address address;

    // Normal constructor
    Student(String name, Address address) {
        this.name = name;
        this.address = address;
    }


    Student(Student s) {
        this.name = s.name;
        this.address = s.address;         // same reference copied   this is Shallow Copy Constructor
        
      //  this.address = new Address(s.address.city);        // new object created   this is Deep Copy Constructor
    }
}

public class ShallowCopyConstructor {
    public static void main(String[] args) {

        Address addr = new Address("Chennai");
        Student s1 = new Student("Siva", addr);

        Student s2 = new Student(s1);

        // Change in s2 also affects s1 (same Address object)
        s2.address.city = "Bangalore";

        System.out.println(s1.name + " - " + s1.address.city);
        System.out.println(s2.name + " - " + s2.address.city);
    }
}
