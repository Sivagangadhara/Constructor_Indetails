package com.constructor;

// 4. Constructor Overloading
class Test3 {
    String name;
    int id;
    String village;

    // No parameter constructor
    public Test3() {
        this.name = "Siva";
        System.out.println("No Parameter Constructor");
    }

    // Single parameter constructor
    public Test3(String name) {
        this.name = name;   
        System.out.println("Single Parameter Constructor");
    }

    // Two parameter constructor
    public Test3(String name, int id) {
        this.name = name;
        this.id = id;
        System.out.println("Two Parameter Constructor");
    }

    // Three parameter constructor
    public Test3(String name, int id, String village) {
        this.name = name;
        this.id = id;
        this.village = village;
        System.out.println("Three Parameter Constructor");
    }
}

public class ConstructorOverloading {
    public static void main(String[] args) {
        Test3 test = new Test3();                    // No parameter
        Test3 test1 = new Test3("Siva");             // Single parameter
        Test3 test2 = new Test3("Siva", 25);         // Two parameters
        Test3 test3 = new Test3("Siva", 25, "GPM");  // Three parameters
    }
}
