package com.java8;

public class Annoymous {
	//before java 8
	Runnable r = new Runnable() {

		@Override
		public void run() {
			System.out.println("Runnable Implementation Using Anonymous Inner Class");
		}
	};
	public static void main(String[] args) {
		Runnable r=() -> System.out.println("Runnable Implementation Using Lambda Expressions");
			
	}
}
