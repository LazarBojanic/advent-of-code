package com.lazar.adventofcode.adventofcode2022.day01;

import com.lazar.adventofcode.core.App;
import com.lazar.adventofcode.util.Util;

import java.io.File;
import java.nio.file.Files;
import java.util.List;
public class Day01Part1 implements App {
	private File file;
	private List<String> lines;
	@Override
	public void run() throws Exception {
		file = Util.loadFileFromResources("adventofcode2022/day01.txt");
		lines = Files.readAllLines(file.toPath());
		long maxCalories = findMaxCalories(lines);
		System.out.println(maxCalories);
	}
	private long findMaxCalories(List<String> lines){
		long max = 0;
		long currentCalories = max;
		for(String line : lines){
			if(line.isEmpty()){
				max = Math.max(currentCalories, max);
				currentCalories = 0;
			}
			else{
				currentCalories += Long.parseLong(line);
			}
		}
		return max;
	}
}
