package com.designpattern;

import java.text.DecimalFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class Test {

	public static void main(String[] args) {
			/*String s1="my name is khan";  
			boolean replaceString=s1.equalsIgnoreCase("sksksksk");
			System.out.println(replaceString); */ 

	/*	String x ="A";//A
		x=x.concat("B");//B
		String y="C";//c
		x=x.concat(y);//C
		x.replace('C', 'D');//D
		x.concat(y);
		//final out put ABDC
		System.out.println(x);*/
		
		  Double amount = Double.parseDouble("10629716.78895");
	        //return amount.toString(); // Return as string, no trailing ".0" unless necessary
	        //return amount % 1 == 0 ? String.valueOf(amount.longValue()) : amount.toString();
	        //new DecimalFormat("#.##").format(amount);
	        System.out.println(new DecimalFormat("#.####").format(amount));
		
	}
	}


