package com.constructor;

//1 . Defualt Consturctor implicitly

public class Test {
	String name;
	int id;


	public static void main(String[] args) {

		System.out.println("jvm create Defualt Consturctor at compailtime");
		Test test=new Test();
		System.out.println("Name = "+test.name +" & "+"Id = "+test.id); 
	}

}
