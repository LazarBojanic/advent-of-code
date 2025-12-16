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
		file = Util.loadFileFromResources("adventofcode/day05.txt");
		lines = Files.readAllLines(file.toPath());

	}
	private List<String> findNiceStrings(List<String> lines){
		List<String> niceStrings = new ArrayList<>();
		for(String line : lines){
			boolean rule1 = false;
			boolean rule2 = false;
			boolean rule3 = false;
			Set<Character> vowels = new HashSet<>();
			for(int i = 0; i < line.length(); i++){
				Character c = line.charAt(i);
				if(c.equals('a') || c.equals('e') || c.equals('i') || c.equals('o') || c.equals('u')){
					vowels.add(c);
				}
			}
		}
		return null;
	}
}
