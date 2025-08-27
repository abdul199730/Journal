package com.java8;

public class CalculateSum {
public static void main(String[] args) {
	int number=12345;
	int sumOfDigit = calculateSum(number);
	System.out.println("Sum of digits of" + number + " is:" +sumOfDigit);
}
public static int calculateSum(int number) {
	
	int sum=0;
	while(number !=0) {
		int digit =number%10;//extract the last digit
		sum =sum + digit;
		number =number /10;
		
	}
	return sum;
}
}
