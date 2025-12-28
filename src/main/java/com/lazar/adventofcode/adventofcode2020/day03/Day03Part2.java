package com.lazar.adventofcode.adventofcode2020.day03;

import com.lazar.adventofcode.core.App;
import com.lazar.adventofcode.util.Util;

import java.io.File;
import java.nio.file.Files;
import java.util.List;

public class Day03Part2 implements App {
	private File file;
	private List<String> lines;
	@Override
	public void run() throws Exception {
		file = Util.loadFileFromResources("adventofcode2020/day03.txt");
		lines = Files.readAllLines(file.toPath());
		System.out.println(findTotalNumberOfTreesHit(lines));
	}
	private long findTotalNumberOfTreesHit(List<String> lines) {
		long res = 1;
		res *= findNumberOfTreesHit(lines, 1, 1);
		res *= findNumberOfTreesHit(lines, 3, 1);
		res *= findNumberOfTreesHit(lines, 5, 1);
		res *= findNumberOfTreesHit(lines, 7, 1);
		res *= findNumberOfTreesHit(lines, 1, 2);
		return res;
	}
	private long findNumberOfTreesHit(List<String> lines, int dCol, int dRow) {
		long res = 0;
		int lineLength = lines.getFirst().length();
		int currentRow = 0;
		int currentColumn = 0;
		while (currentRow < lines.size()) {
			if (lines.get(currentRow).charAt(currentColumn) == '#') {
				res++;
			}
			currentColumn += dCol;
			currentColumn %= lineLength;
			currentRow += dRow;
		}
		return res;
	}
}
