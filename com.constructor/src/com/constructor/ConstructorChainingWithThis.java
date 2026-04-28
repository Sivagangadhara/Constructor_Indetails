package com.constructor;

//5.  Constructor Chaining With this()  and super()

class Person {
    String name;
    int id;

  
   
    Person(String name, int id) {
        this.name = name;
        this.id = id;
        System.out.println("Parent Parameterized Constructor: " + name + " " + id);
    }
}

class Student1 extends Person {
    String course;

    
    Student1() {
    	
        this("ram", 26, "java"); 
        System.out.println("Child Default Constructor");
    }

    
    Student1(String name, int id, String course) {
    	 super(name, id); 
        this.course = course;
        System.out.println("Child Parameterized Constructor: " + course);
    }

    void display() {
        System.out.println(name + " - " + id + " - " + course);
    }
}

public class ConstructorChainingWithThis {
    public static void main(String[] args) {
      
        Student1 s1 = new Student1(); 
       
        
    }
}


