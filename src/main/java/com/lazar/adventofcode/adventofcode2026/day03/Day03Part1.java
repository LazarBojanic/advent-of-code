package com.lazar.adventofcode.adventofcode2026.day03;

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
        file = Util.loadFileFromResources("adventofcode2026/day03.txt");
		lines = Files.readAllLines(file.toPath());
		int numberOfSquares = findNumberOfSquares(lines);
		System.out.println(numberOfSquares);
	}
	private int findNumberOfSquares(List<String> lines){
		int res = 0;
		int x = lines.getFirst().length();
		int y = lines.size();
		int maxSize = Integer.min(x, y) - 1;
		for(int size = 1; size < maxSize; size++){
			for(int i = 0; i < x - size; i++){
				for(int j = 0; j < y - size; j++){
					if(checkIfSquare(lines, i, j, size)){
						res++;
					}
				}
			}
		}

		return res;
	}
	private boolean checkIfSquare(List<String> lines, int x, int y, int size){
		char topLeft = lines.get(y).charAt(x);
		char topRight = lines.get(y).charAt(x + size);
		char bottomLeft = lines.get(y + size).charAt(x);
		char bottomRight = lines.get(y + size).charAt(x + size);
		return topLeft == '#' && topRight == '#' && bottomLeft == '#' && bottomRight == '#';
	}
}
