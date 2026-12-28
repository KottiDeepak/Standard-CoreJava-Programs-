package com.nit.staticNonStaticBlock;

public class Demo5 {

	public Demo5(int a) {
		System.out.println("Hellu");
	}

	public static void main(String[] args) {
		System.out.println();
		new Demo5Child();
	}
}

class Demo5Child extends Demo5 {

	public Demo5Child(int b, int c) {
		super(10);
		System.out.println("Good");
	}

	public Demo5Child() {
		super(20);
		System.out.println("Byee");
	}
}