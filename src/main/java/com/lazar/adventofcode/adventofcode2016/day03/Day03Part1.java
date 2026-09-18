package com.lazar.adventofcode.adventofcode2016.day03;

import com.lazar.adventofcode.core.App;
import com.lazar.adventofcode.util.Util;

import java.io.File;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.List;
public class Day03Part1 implements App {
	private File file;
	private List<String> lines;
	@Override
	public void run() throws Exception {
		file = Util.loadFileFromResources("adventofcode2016/day03.txt");
		lines = Files.readAllLines(file.toPath());
		System.out.println(countValidTriangles(lines));
	}
	private boolean isValidTriangle(int a, int b, int c) {
		return a + b > c && a + c > b && b + c > a;
	}
	private int countValidTriangles(List<String> lines){
		int count = 0;
		for (String line : lines) {
			String[] parts = line.trim().split("\\s+");
			int a = Integer.parseInt(parts[0]);
			int b = Integer.parseInt(parts[1]);
			int c = Integer.parseInt(parts[2]);
			if (isValidTriangle(a, b, c)) {
				count++;
			}
		}
		return count;
	}

}
