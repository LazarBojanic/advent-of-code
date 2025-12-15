package com.lazar.adventofcode.adventofcode2015.day01;

import com.lazar.adventofcode.core.App;
import com.lazar.adventofcode.util.Util;

import java.io.File;
import java.nio.file.Files;

public class Day01Part2 implements App {
	private File file;
	private String input;
	@Override
	public void run() throws Exception {
		file = Util.loadFileFromResources("adventofcode2015/day01.txt");
		input = Files.readString(file.toPath());
		System.out.println(calcBasement(input));
	}
	private int calcBasement(String input) {
		int floor = 0;
		for(int i = 0; i < input.length(); i++) {
			char current = input.charAt(i);
			if(current == '(') {
				floor++;
			}
			else if(current == ')') {
				floor--;
			}
			if(floor == -1){
				return i + 1;
			}
		}
		return -1;
	}
}
