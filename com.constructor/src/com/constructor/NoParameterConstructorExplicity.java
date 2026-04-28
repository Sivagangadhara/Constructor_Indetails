package com.constructor;

// 2 . No-Parameter constructor (explicitly written by you) And 3.  Parameter constructor

class Test1 {
	String name;
	int id;

	public Test1() {
		this.name = "siva";
		this.id = 25;
		System.out.println("No-Parameter constructor");
	}
	public Test1(String name) {
		this.name=name;
		System.out.println("Argument Constructor");
	}

}

public class NoParameterConstructorExplicity {

	public static void main(String args[]) {

		Test1 test1 = new Test1();
		Test1 test2=new Test1("Ram");

		
		System.out.println("test1 Object Reference Values\n"+"Name = " + test1.name + "\nId = " + test1.id);
		System.out.println("test2 Object Reference Values\n"+"Name : "+test2.name);

	}

}
