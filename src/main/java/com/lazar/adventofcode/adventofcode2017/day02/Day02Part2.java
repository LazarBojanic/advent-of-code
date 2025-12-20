package com.lazar.adventofcode.adventofcode2017.day02;

import com.lazar.adventofcode.core.App;
import com.lazar.adventofcode.util.Util;

import java.io.File;
import java.nio.file.Files;
import java.util.List;

public class Day02Part2 implements App {
	private File file;
	private List<String> lines;

	@Override
	public void run() throws Exception {
		file = Util.loadFileFromResources("adventofcode2017/day02.txt");
		lines = Files.readAllLines(file.toPath());
		System.out.println(findChecksum(lines));
	}

	private long findChecksum(List<String> lines) {
		long res = 0;
		for (String line : lines) {
			String[] numbers = line.split("\\s+");
			boolean found = false;
			for (int i = 0; i < numbers.length && !found; i++) {
				long a = Long.parseLong(numbers[i]);
				for (int j = 0; j < numbers.length; j++) {
					if (i != j) {
						long b = Long.parseLong(numbers[j]);
						if (a % b == 0) {
							res += a / b;
							found = true;
							break;
						}
					}
				}
			}
		}
		return res;
	}
}
