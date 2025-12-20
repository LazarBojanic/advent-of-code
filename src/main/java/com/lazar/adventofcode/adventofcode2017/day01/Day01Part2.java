package com.lazar.adventofcode.adventofcode2017.day01;

import com.lazar.adventofcode.core.App;
import com.lazar.adventofcode.util.Util;

import java.io.File;
import java.nio.file.Files;

public class Day01Part2 implements App {
	private File file;
	private String input;
	private int result;
	@Override
	public void run() throws Exception {
		file = Util.loadFileFromResources("adventofcode2017/day01.txt");
		input = Files.readString(file.toPath());
		System.out.println(findResult(input));
	}
	private int findResult(String input) {
		int result = 0;
		for (int i = 0; i < input.length(); i++) {
			int currentDigit = Integer.parseInt(String.valueOf(input.charAt(i)));
			if(matchesNext(i, input)){
				result += currentDigit;
			}
		}
		return result;
	}
	private boolean matchesNext(int currentIndex, String input) {
		int distance = input.length() / 2;
		int nextIndex = currentIndex + distance;

		if(nextIndex >= input.length()){
			nextIndex -= input.length();
		}

		int currentDigit = Integer.parseInt(String.valueOf(input.charAt(currentIndex)));
		int nextDigit = Integer.parseInt(String.valueOf(input.charAt(nextIndex)));
		return currentDigit == nextDigit;
	}
}
