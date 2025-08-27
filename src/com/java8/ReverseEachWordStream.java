package com.java8;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

public class ReverseEachWordStream {

	public static void main(String[] args) {
		
		int [] arr1={5,2,9};
        int [] arr2={8,2,9};
        
        List<Integer> mergedList =new ArrayList<Integer>();
        for(int first:arr1) {
        	mergedList.add(first);
        }
        
        for(int second:arr2) {
        	mergedList.add(second);
        }
        
        Collections.sort(mergedList);
        System.out.println(mergedList);
        
        
		System.out.println("hi");
		String str = "Java is a Good Programming Language";
		String result = Arrays.stream(str.split(" "))
				.map(word -> new StringBuilder
						(word).reverse().toString()).collect(Collectors.joining(" "));
		 
		
		System.out.println("Original: " + str);
	        System.out.println("Reversed: " + result);	}
}
