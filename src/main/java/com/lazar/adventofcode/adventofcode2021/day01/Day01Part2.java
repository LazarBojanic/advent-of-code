package com.lazar.adventofcode.adventofcode2021.day01;

import com.lazar.adventofcode.core.App;
import com.lazar.adventofcode.util.Util;

import java.io.File;
import java.nio.file.Files;
import java.util.List;

public class Day01Part2 implements App {
	private File file;
	private List<String> lines;

	@Override
	public void run() throws Exception {
		file = Util.loadFileFromResources("adventofcode2021/day01.txt");
		lines = Files.readAllLines(file.toPath());
		System.out.println(getNumberOfIncreasedMeasurements(lines));
	}

	private int getNumberOfIncreasedMeasurements(List<String> lines) {
		int res = 0;
		int previousSum =
			Integer.parseInt(lines.get(0)) +
				Integer.parseInt(lines.get(1)) +
				Integer.parseInt(lines.get(2));
		for (int i = 1; i <= lines.size() - 3; i++) {
			int currentSum =
				Integer.parseInt(lines.get(i)) +
					Integer.parseInt(lines.get(i + 1)) +
					Integer.parseInt(lines.get(i + 2));
			if (currentSum > previousSum) {
				res++;
			}
			previousSum = currentSum;
		}
		return res;
	}
}
