package com.java8;

public class A {
	private int x=1;
	void set(int x) {
		this.x=x;
		}
	void print() {
		System.out.println(x);
	}

	public static void main(String[] args) {
		A a=new A();
		a.set(42);
		a.print();
	}
}
