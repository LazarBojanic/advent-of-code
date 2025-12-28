package com.lazar.adventofcode.adventofcode2020.day01;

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
		file = Util.loadFileFromResources("adventofcode2020/day01.txt");
		lines = Files.readAllLines(file.toPath());
		System.out.println(findResult(lines));
	}
	private int findResult(List<String> lines) {
		int result = 0;
		int target = 2020;
		for(int i = 0; i < lines.size(); i++) {
			for(int j = i + 1; j < lines.size(); j++) {
				int firstNum = Integer.parseInt(lines.get(i));
				int secondNum = Integer.parseInt(lines.get(j));
				if(firstNum + secondNum == target) {
					result = firstNum * secondNum;
				}
			}
		}
		return result;
	}
}
