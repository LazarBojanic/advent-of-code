package com.lazar.adventofcode.adventofcode2025.day06;

import com.lazar.adventofcode.core.App;
import com.lazar.adventofcode.util.Util;

import java.io.File;
import java.nio.file.Files;
import java.util.List;

public class Day06Part1 implements App {
	private File file;
	private List<String> lines;
	private String[][] matrix;
	private String[][] rotatedMatrix;
	@Override
	public void run() throws Exception {
		file = Util.loadFileFromResources("adventofcode2025/day06.txt");
		lines = Files.readAllLines(file.toPath());
		int numRows = lines.size();
		int numCols = lines.getFirst().split("\\s+").length;
		matrix = new String[numRows][numCols];
		for (int i = 0; i < numRows; i++) {
			String[] arr = lines.get(i).split("\\s+");
			for (int j = 0; j < numCols; j++) {
				matrix[i][j] = arr[j];
			}
		}
		rotatedMatrix = rotateMatrixClockwise(matrix);
		Util.printMatrix(rotatedMatrix);
		System.out.println(processMatrix(rotatedMatrix));
	}
	private String[][] rotateMatrixClockwise(String[][] matrix) {
		int rows = matrix.length;
		int cols = matrix[0].length;
		String[][] result = new String[cols][rows];

		for (int i = 0; i < rows; i++) {
			for (int j = 0; j < cols; j++) {
				result[j][rows - 1 - i] = matrix[i][j];
			}
		}
		return result;
	}
	private long processMatrix(String[][] matrix) {
		long result = 0;
		int rows = matrix.length;
		int cols = matrix[0].length;
		for (int i = 0; i < rows; i++) {
			String operator = matrix[i][0];
			long rowAddResult = 0L;
			long rowMultiplyResult = 1L;
			for (int j = 1; j < cols; j++) {
				if(operator.equals("+")){
					rowAddResult += Long.parseLong(matrix[i][j]);
				}
				else if(operator.equals("*")){
					rowMultiplyResult *= Long.parseLong(matrix[i][j]);
				}
			}
			if(operator.equals("+")){
				result += rowAddResult;
			}
			else if(operator.equals("*")){
				result += rowMultiplyResult;
			}
		}
		return result;
	}
}
