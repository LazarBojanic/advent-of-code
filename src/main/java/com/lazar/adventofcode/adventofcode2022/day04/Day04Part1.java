package com.lazar.adventofcode.adventofcode2022.day04;

import com.lazar.adventofcode.core.App;
import com.lazar.adventofcode.util.Util;

import java.io.File;
import java.nio.file.Files;
import java.util.List;

public class Day04Part1 implements App {
	private File file;
	private List<String> lines;
	@Override
	public void run() throws Exception {
		file = Util.loadFileFromResources("adventofcode2022/day04.txt");
		lines = Files.readAllLines(file.toPath());
		System.out.println(solve(lines));
	}

	private int solve(List<String> lines){
		int sum = 0;
		for(String line : lines){
			String[] parts = line.split(",");
			String[] firstParts = parts[0].split("-");
			String[] secondParts = parts[1].split("-");
			int firstLower = Integer.parseInt(firstParts[0]);
			int firstUpper = Integer.parseInt(firstParts[1]);
			int secondLower = Integer.parseInt(secondParts[0]);
			int secondUpper = Integer.parseInt(secondParts[1]);
			if((firstLower <= secondLower && firstUpper >= secondUpper) || secondLower <= firstLower && secondUpper >= firstUpper){
				sum++;
			}
		}
		return sum;
	}
}
