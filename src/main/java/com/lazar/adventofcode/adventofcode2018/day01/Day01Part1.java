package com.lazar.adventofcode.adventofcode2018.day01;

import com.lazar.adventofcode.core.App;
import com.lazar.adventofcode.util.Util;

import java.io.File;
import java.nio.file.Files;
import java.util.List;

public class Day01Part1 implements App {
	private File file;
	private List<String> lines;
	private long result;
	@Override
	public void run() throws Exception {
		file = Util.loadFileFromResources("adventofcode2018/day01.txt");
		lines = Files.readAllLines(file.toPath());
		result = calculateFrequency(lines);
		System.out.println(result);
	}
	private long calculateFrequency(List<String> lines) {
		long result = 0;
		for (String line : lines) {
			long value = Long.parseLong(line.substring(1));
			if(line.charAt(0) == '+'){
				result += value;
			}
			else if(line.charAt(0) == '-'){
				result -= value;
			}
		}
		return result;
	}
}
