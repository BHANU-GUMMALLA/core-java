package com.javaintro;

//public class student {
//	void method1() {
//		method3();
//		System.out.println("method1 is called");
//	}
//	void method2() {
//		method1();
//		System.out.println("method2 is called");
//	}
//	static void method3() {
//		System.out.println("method3 is called");
//	}
//	public static void main(String[]args) {
//		System.out.println("main method started");
//		student obj= new student();
//		obj.method2();
//		
//	}
//
//}
//**************************************
//print message(instance method)
//class student {
//	void show() {  //instance method
//		System.out.println("Hello java");
//	}
//	public static void main(String[] args) {  //main method
//		student obj=new student();
//		obj.show();
//	}
//}
//*****************************************
//print message (Static method)
//class student {
//	static void show() {
//		System.out.println("Welcome");
//	}
//	public static void main(String[] ags) {
//		show();
//	}
//}
//***************************
//class student {
//	void instancemethod() {
//		System.out.println("Instance method");
//	}
//	static void staticmethod() {
//		System.out.println("static method");
//	}
//	public static void main(String[] args) {
//		student s=new student(); //object creation 
//		s.instancemethod();//calling instance
//		staticmethod();//calling static 
//	}
//}
//*********************************************
//class student{
//	void show1() {
//		System.out.println("hello");
//	}
//	static void show2() {
//		System.out.println("world");
//	}
//	public static void main(String[] args) {
//		student s= new student();
//		s.show1();
//		show2();
//	}
//}
//class student{
//	void add() {
//		int	a = 10 ,b= 5;
//		System.out.println("addition :"+(a+b));
//	}
//	static void multiply() {
//		int a=10 ,b=5;
//		System.out.println("multiply':" +(a*b));
//	}
//	public static void main(String[] args) {
//		student s= new student();
//		s.add();
//		multiply();
//	}
//}
//*************************************************
class student 