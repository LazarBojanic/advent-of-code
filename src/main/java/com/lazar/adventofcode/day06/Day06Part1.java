package com.lazar.adventofcode.day06;

import com.lazar.adventofcode.core.App;
import com.lazar.adventofcode.util.Util;

import java.io.File;
import java.nio.file.Files;
import java.util.List;

public class Day06Part1 implements App {
	private File file;
	private List<String> lines;
	private String[][] matrix;
	@Override
	public void run() throws Exception {
		file = Util.loadFileFromResources("day06.txt");
		lines = Files.readAllLines(file.toPath());
		int numRows = lines.size();
		int numCols = lines.getFirst().split("\\s+").length;
		matrix = new String[numCols][numRows];
		for (int i = 0; i < numRows; i++) {
			String[] arr = lines.get(i).split("\\s+");
			for (int j = 0; j < numCols; j++) {
				matrix[j][i] = arr[j];
			}
		}
		Util.printMatrix(matrix);
	}
}
