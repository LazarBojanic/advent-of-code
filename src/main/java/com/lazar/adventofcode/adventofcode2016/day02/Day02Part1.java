package com.lazar.adventofcode.adventofcode2016.day02;

import com.lazar.adventofcode.core.App;
import com.lazar.adventofcode.util.Util;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.File;
import java.nio.file.Files;
import java.util.List;

public class Day02Part1 implements App {
	@Data
	@NoArgsConstructor
	@AllArgsConstructor
	public class Digit{
		public String value;
		public Coordinate coordinate;
	}
	@Data
	@NoArgsConstructor
	@AllArgsConstructor
	public class Coordinate{
		public int row;
		public int col;
	}
	private File file;
	private List<String> lines;
	private Digit[][] numpad;

	@Override
	public void run() throws Exception {
		file = Util.loadFileFromResources("adventofcode2016/day02.txt");
		numpad = new Digit[][]{
			{new Digit("1", new Coordinate(0, 0)), new Digit("2", new Coordinate(0, 1)), new Digit("3", new Coordinate(0, 2))},
			{new Digit("4", new Coordinate(1, 0)), new Digit("5", new Coordinate(1, 1)), new Digit("6", new Coordinate(1, 2))},
			{new Digit("7", new Coordinate(2, 0)), new Digit("8", new Coordinate(2, 1)), new Digit("9", new Coordinate(2, 2))}
		};
		lines = Files.readAllLines(file.toPath());
		System.out.println(getCode(lines));
	}

	private String getCode(List<String> lines) {
		StringBuilder codeStringBuilder = new StringBuilder();
		Digit currentDigit = nextDigit(numpad[1][1], lines.getFirst());
		codeStringBuilder.append(currentDigit.value);
		for (int i = 1; i < lines.size(); i++) {
			currentDigit = nextDigit(currentDigit, lines.get(i));
			codeStringBuilder.append(currentDigit.value);
		}
		return codeStringBuilder.toString();
	}

	private Digit nextDigit(Digit currentDigit, String line) {
		Coordinate currentCoordinate = new Coordinate(currentDigit.coordinate.row, currentDigit.coordinate.col);
		int newRow = 0;
		int newCol = 0;
		for (int i = 0; i < line.length(); i++) {
			String move = line.charAt(i) + "";
			if(move.equals("U")){
				newRow = currentCoordinate.row - 1;
			}
			else if(move.equals("D")){
				newRow = currentCoordinate.row + 1;
			}
			else if(move.equals("L")){
				newCol = currentCoordinate.col - 1;
			}
			else{
				newCol = currentCoordinate.col + 1;
			}
			if (newRow >= 0 && newRow < 3 && newCol >= 0 && newCol < 3) {
				currentCoordinate.row = newRow;
				currentCoordinate.col = newCol;
			}
		}
		return numpad[currentCoordinate.row][currentCoordinate.col];

	}

}
