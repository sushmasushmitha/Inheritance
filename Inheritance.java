package com.assignmenets;
class Employee{
	String emp_name;
	int age;
	Employee(){
		this.emp_name="sushma";
		this.age=23;
	}
	public void displayDetails() {
		System.out.println("parent class details");
	}
}
class Manager extends Employee{
	@Override
	public void displayDetails() {
		System.out.println("child class details");
		System.out.println("name: "+super.emp_name);
		System.out.println("age: "+super.age);
		
	}
	
}
class Animal{
	String name;
	Animal(){
		this.name="sushma";
	System.out.println("parent class");
	}
	public void hello() {
		System.out.println("parent hello");
	}
}
class Dog extends Animal{
	Dog(){
       System.out.println("child class");
	}
	@Override
	public void hello() {
		System.out.println("child hello");
	}
	public  void printString() {
		System.out.println("parent class variable"+super.name);
	}
	
}
public class Inheritance {
	public static void main(String[] args) {
//	Dog a = new Dog();
//	a.hello();
//	a.printString();
	Manager m = new Manager();
	m.displayDetails();
	}
}
//overriding conecept is not worked for static methods static is a single copy class
