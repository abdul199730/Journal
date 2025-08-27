package com.java8;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;
import java.util.stream.IntStream;

public class OnsortedList {

	public static void main(String[] args) {
		int [] arr1={5,2,9};
        int [] arr2={3,2,9,5};
        
        //using arraylist List
        
       /* List<Integer> mergedList = new ArrayList();
        		
        		for(int first:arr1) {
        			mergedList.add(first);
        		}
        
        for(int second:arr2) {
			mergedList.add(second);
		}
        
        Collections.sort(mergedList);
        
        System.out.println(mergedList);
        
	}*/
	
	 //when dont want duplicte but according to some sorting order
        
        //when dont want duplicte but according to some sorting order
    	
    Set<Integer> setobj =new HashSet<Integer>();
    	
    for(int first :arr1) {
    	setobj.add(first);
    }

    for(int second :arr2) {
    	setobj.add(second);
    }
    
    System.out.println(setobj);

	
    
    int[] mergedArray = IntStream.concat
    		(Arrays.stream(arr1), Arrays.stream(arr2)).sorted().distinct().toArray();
		System.out.println("Using java 8::" +Arrays.toString(mergedArray));

	
}

}


