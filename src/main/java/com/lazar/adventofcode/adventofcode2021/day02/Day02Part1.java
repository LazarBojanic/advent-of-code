package com.lazar.adventofcode.adventofcode2021.day02;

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
	public static class Coordinate{
		int horizontal;
		int depth;
	}
	private File file;
	private List<String> lines;
	@Override
	public void run() throws Exception {
		file = Util.loadFileFromResources("adventofcode2021/day02.txt");
		lines = Files.readAllLines(file.toPath());
		System.out.println(calculateResult(lines));
	}
	private int calculateResult(List<String> lines){
		Coordinate currentCoordinate = new Coordinate(0, 0);
		for(String line : lines){
			currentCoordinate = move(currentCoordinate, line);
		}
		return currentCoordinate.depth * currentCoordinate.horizontal;
	}
	private Coordinate move(Coordinate start, String move){
		Coordinate end = new Coordinate(start.horizontal, start.depth);
		String[] parts = move.split(" ");
		String direction = parts[0];
		int distance = Integer.parseInt(parts[1]);
		switch (direction) {
			case "up" -> {
				end.depth -= distance;
			}
			case "forward" -> {
				end.horizontal += distance;
			}
			case "down" -> {
				end.depth += distance;
			}
		}
		return end;
	}
}
