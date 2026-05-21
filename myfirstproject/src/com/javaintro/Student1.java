package com.javaintro;

public class Student1 {
	int stuid;
	String stuname;
	int sturollno;    
	protected void finalize() {
		System.out.println("finalized method");
	}

	public static void main(String[] args) {
		Student1 s1 = new Student1();
		Student1 s2 = new Student1();
		Student1 s3 = new Student1();
		System.out.println(s1);
		System.out.println(s2);
		System.out.println(s1);
		System.out.println("main method end");
		s1 = null;
		s2 = null;
		s3 = null;
		s2 = s1;
		s3 = s2;
		System.gc();
		
	}

}
