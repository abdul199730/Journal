package com.java8;

public class CharacterCount {
	public static void main(String[] args) {
		 String input = "aaaaaaaabccdssss";
	        printCharacterCount(input);
	}

	public static void printCharacterCount(String input) {
		if (input == null || input.isEmpty()) {
			return;
		}

		int length = input.length();
		int count = 0;

		for (int i = 1; i <length; i++) {
			if (input.charAt(i) == input.charAt(i - 1)) {
				count++;//// Increment count if same character as the previous one
			} else {
				// Print previous character and its count
				System.out.print(input.charAt(i - 1) + "" + count);
				count = 1; // Reset count for the new character
			}
		}

		System.out.print(input.charAt(length - 1) + "" + count);

	}
}
