package com.java8;

public class ReverseEachWord {

	public static void main(String[] args) {
		String str ="Java is a Good Programing Languae";
		reverseEachWordsOfString(str);
	
	}
	
	public static void reverseEachWordsOfString(String input) {
        String[] words = input.split(" ");
        String reversedString = "";

        for (int i = 0; i < words.length; i++) {
            String word = words[i];
            String reversedWord = "";

            // Corrected: use j, not i
            for (int j = 0; j < word.length(); j++) {
                reversedWord = word.charAt(j) + reversedWord;
            }

            reversedString += reversedWord + " ";
        }

        System.out.println("Original: " + input);
        System.out.println("Reversed: " + reversedString.trim());
    }
}
