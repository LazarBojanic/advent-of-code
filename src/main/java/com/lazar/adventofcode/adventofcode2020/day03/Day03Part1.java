package com.lazar.adventofcode.adventofcode2020.day03;

import com.lazar.adventofcode.core.App;
import com.lazar.adventofcode.util.Util;

import java.io.File;
import java.nio.file.Files;
import java.util.List;

public class Day03Part1 implements App {
	private File file;
	private List<String> lines;
	@Override
	public void run() throws Exception {
		file = Util.loadFileFromResources("adventofcode2020/day03.txt");
		lines = Files.readAllLines(file.toPath());
		System.out.println(findNumberOfTreesHit(lines));
	}
	private int findNumberOfTreesHit(List<String> lines){
		int res = 0;
		int lineLength = lines.getFirst().length();
		int currentRow = 0;
		int currentColumn = 0;
		while (currentRow < lines.size()) {
			if (lines.get(currentRow).charAt(currentColumn) == '#') {
				res++;
			}
			currentColumn += 3;
			currentColumn %= lineLength;
			currentRow++;
		}
		return res;
	}
}
