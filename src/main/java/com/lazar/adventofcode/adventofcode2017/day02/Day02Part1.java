package com.lazar.adventofcode.adventofcode2017.day02;

import com.lazar.adventofcode.core.App;
import com.lazar.adventofcode.util.Util;

import java.io.File;
import java.nio.file.Files;
import java.util.List;

public class Day02Part1 implements App {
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
			long min = Long.MAX_VALUE;
			long max = Long.MIN_VALUE;
			for (String s : numbers) {
				long number = Long.parseLong(s);
				min = Math.min(min, number);
				max = Math.max(max, number);
			}
			long diff = max - min;
			res += diff;
		}
		return res;
	}
}
