package com.lazar.adventofcode.adventofcode2015.day05;

import com.lazar.adventofcode.core.App;
import com.lazar.adventofcode.util.Util;

import java.io.File;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Day05Part1 implements App {
	private File file;
	private List<String> lines;

	@Override
	public void run() throws Exception {
		file = Util.loadFileFromResources("adventofcode2015/day05.txt");
		lines = Files.readAllLines(file.toPath());
		System.out.println(findNiceStrings(lines).size());
	}

	private List<String> findNiceStrings(List<String> lines) {
		List<String> niceStrings = new ArrayList<>();
		for (String line : lines) {
			boolean niceString;
			boolean rule1 = false;
			boolean rule2 = false;
			boolean rule3 = true;
			List<Character> vowels = new ArrayList<>();
			for (int i = 0; i < line.length(); i++) {
				Character prev;
				Character current = line.charAt(i);
				if (current.equals('a') || current.equals('e') || current.equals('i') || current.equals('o') || current.equals('u')) {
					vowels.add(current);
				}
				if (i > 0) {
					prev = line.charAt(i - 1);
					if(prev.equals(current)) {
						rule2 = true;
					}
					String concat = "" + prev + current;
					if(concat.equals("ab") || concat.equals("cd") || concat.equals("pq") || concat.equals("xy")) {
						rule3 = false;
					}
				}
			}
			if(vowels.size() >= 3){
				rule1 = true;
			}
			niceString = rule1 && rule2 && rule3;
			System.out.println(line + ": " + niceString);
			if(niceString) {
				niceStrings.add(line);
			}
		}
		return niceStrings;
	}
}
