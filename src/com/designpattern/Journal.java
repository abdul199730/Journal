package com.designpattern;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintStream;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Journal {

	private final List<String> entries = new ArrayList<>();
	private static int count = 0;

	public void addEntry(String text) {
		entries.add("" + (++count) + ":" + text);
	}

	public void removeEntry(int index) {
		entries.remove(index);
	}

	@Override
	public String toString() {
		return String.join(System.lineSeparator(), entries);
	}

	public List<String> getEntries() {
		return new ArrayList<>(entries); // Return a copy to maintain encapsulation
	}
}

class Persistence {
	public void saveToFile(Journal journal, String filename, boolean overwrite) throws FileNotFoundException {
		if (overwrite || new File(filename).exists()) {
			try (PrintStream out = new PrintStream(filename)) {
				out.println(journal.toString());
			}
		}
	}

	public void load(String filename, Journal journal) throws FileNotFoundException {
		try (Scanner scanner = new Scanner(new File(filename))) {
			while (scanner.hasNextLine()) {
				String line = scanner.nextLine();
				journal.addEntry(line); // Assumes entries in the file are formatted correctly
			}
		}
	}

	public void load(URL url, Journal journal) throws IOException {
		try (BufferedReader reader = new BufferedReader(new InputStreamReader(url.openStream()))) {
			String line;
			while ((line = reader.readLine()) != null) {
				journal.addEntry(line); // Assumes entries in the URL are formatted correctly
			}
		}
	}
}

class Demo {
	public static void main(String[] args) throws Exception {
		Journal journal = new Journal();
		journal.addEntry("I cried today");
		journal.addEntry("I ate a bug");
		journal.addEntry("I solved the problem");
		System.out.println("Current Journal Entries:");
		System.out.println(journal);

		Persistence persistence = new Persistence();
		String filename = "C:\\Users\\Abdul.Majid\\Desktop\\doucments\\temp\\journal.txt";
		persistence.saveToFile(journal, filename, true);

		// Load entries back from the file
		Journal loadedJournal = new Journal();
		persistence.load(filename, loadedJournal);
		System.out.println("\nLoaded Journal Entries:");
		System.out.println(loadedJournal);

		// Example of loading from a URL (make sure to use a valid URL)
		// URL url = new URL("http://example.com/journal.txt");
		// persistence.load(url, loadedJournal);

		Runtime.getRuntime().exec("notepad.exe " + filename);
	}
}