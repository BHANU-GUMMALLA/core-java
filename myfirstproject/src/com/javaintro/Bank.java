package com.javaintro;

public class Bank {
	static int serial = 1235760;
	String name;
	int balance;
	String mobileno;
	int accno;
	{
		serial++;
		accno=serial;
	}

	public static void main(String[] args) {
		Bank b1 = new Bank();
		b1.name = "bhanu";
		b1.balance = 5000;
		b1.mobileno = "8978834399";
		b1.display();
		Bank b2 =new Bank();
		b2.name ="sri";
		b2.balance = 4000;
		b2.mobileno ="9705615364";
		b2.display();
	}
	void display() {
		System.out.println("name :" + name);
		System.out.println("balance :" + balance);
		System.out.println("mobileno :" + mobileno);
		System.out.println(serial );
		System.out.println(accno);
	}

}
