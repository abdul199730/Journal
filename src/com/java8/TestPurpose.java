package com.java8;

public class TestPurpose {
	public static void main(String[] args) {
		
		String str ="Hi Abdul Majid";
		//String output=str.replace("Abdul", "");
		//System.out.println(output);
		/*long numberOfSpaceCount = str.chars().
				filter(con ->con ==' ').count();
		System.out.println(numberOfSpaceCount);*/
		//need to print py
		
		int pyramidnumber = 5;
		
		for(int i=1; i<=pyramidnumber; i++) {
			//it will print the space
			for(int j=1; j<=pyramidnumber -i; j++) {
				System.out.print(" ");
				
			}
			//for printing *
			for(int k=1; k<=2 * i -1; k++) {
				System.out.print("*");
				
			}
			System.out.println();
		}
		
		
		
	}
	
	
	

}
