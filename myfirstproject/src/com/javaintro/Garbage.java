package com.javaintro;


//public class Garbage {
//	Garbage t;
//	protected void finalize() {
//		System.out.println("final");
//	}
//
//	public static void main(String[] args) {
//		System.out.println("hiiiiiiii");
//		Garbage t1 = new Garbage();
//		Garbage t2 = new Garbage();
//		System.out.println("hi");
//		t1 = t2;
//		t2 = t1;
//		t1 = null;
//		t2 = null;
//		System.out.println("helo");
//		System.gc();
//		System.out.println("hey");
//
//	}
//
//}
public class Garbage {
	void display() {
		System.out.println("hii");
	}
	public static void main(String[] args) {
		
	
		Garbage t1 =new Garbage();
		t1.display();
		
	}
}
