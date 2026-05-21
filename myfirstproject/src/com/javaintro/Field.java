package com.javaintro;

public class Field {
	static String storename = "Apollo";
	int proid;
	String proname;
	int proprice;
	public static void main(String[] args) {
		Field F1 = new Field();
		F1.proid = 1234;
		F1.proname = "hairoil";
		F1.proprice = 130;
		F1.method1();
		Field F2 = new Field();
		F2.proid = 4561;
		F2.proname = "soap";
		F2.proprice = 90;
		F2.method1();
		
	}
	void method1() {
		System.out.println("productname :" + proname);
		System.out.println("productid :" + proid);
		System.out.println("productprice :" + proprice);
		System.out.println("Storename :" + storename);
			
		}

}
