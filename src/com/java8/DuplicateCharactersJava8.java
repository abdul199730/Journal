package com.java8;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Collectors;

public class DuplicateCharactersJava8 {

	public static void main(String[] args) {
        String input = "programming";
        countFrequency(input);
		//findDuplicateChar(input);
	}
	public static void findDuplicateChar(String input) {
		
		//conver to stream character
		Map<Character, Long> characterCount = input.chars().mapToObj
				(c ->(char) c).collect(Collectors.groupingBy
						(Function.identity(),Collectors.counting()));
		
        System.out.println("Duplicate characters in \"" + input + "\":");
        
        characterCount.entrySet().stream()
        .filter(entry ->entry.getValue() >1).forEach(entry ->System.out.println(entry.getKey() + ": " +entry.getValue()));

	}
	public static void countFrequency(String input) {
		Map<Character, Integer> characterCountMap = new HashMap();
		char[] charArray = input.toCharArray();
		
		for(char c:charArray) {
			if(characterCountMap.containsKey(c)) {
				//if character is present in charactercoutnmap map then increement this

				characterCountMap.put(c, characterCountMap.get(c)+1);
			}else {
				//if charater is not present then charactercoutnmap with 1 and its value

				characterCountMap.put(c, 1);

			}
		}
		
		Set<Character> charsInString = characterCountMap.keySet();
		for(Character ch:charsInString) {
			 if(characterCountMap.get(ch)>1) {
				 System.out.println(ch + ": " +characterCountMap );
			 }
		}
		//we need to itrate characterCountMap in forEach
		
		for(Map.Entry<Character, Integer> entry:characterCountMap.entrySet()) {
			System.out.println(entry.getKey() + " " +entry.getValue());
		}
		
	}
}
