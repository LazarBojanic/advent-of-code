package com.lazar.adventofcode.adventofcode2015.day01;

import com.lazar.adventofcode.core.App;
import com.lazar.adventofcode.util.Util;

import java.io.File;
import java.nio.file.Files;

public class Day01Part1 implements App {
	private File file;
	private String input;
	@Override
	public void run() throws Exception {
		file = Util.loadFileFromResources("adventofcode2015/day01.txt");
		input = Files.readString(file.toPath());
		System.out.println(calcFloor(input));
	}
	private int calcFloor(String input) {
		int floor = 0;
		for(Character c : input.toCharArray()) {
			if(c == '(') {
				floor++;
			}
			else if(c == ')') {
				floor--;
			}
		}
		return floor;
	}
}
