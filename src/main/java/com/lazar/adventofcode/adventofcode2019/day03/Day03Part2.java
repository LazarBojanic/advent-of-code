package com.lazar.adventofcode.adventofcode2019.day03;

import com.lazar.adventofcode.core.App;
import com.lazar.adventofcode.util.Util;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.File;
import java.nio.file.Files;
import java.util.*;

public class Day03Part2 implements App {
	@Data
	@NoArgsConstructor
	@AllArgsConstructor
	public static class Coordinate {
		public int x;
		public int y;
	}

	private File file;
	private List<String> lines;

	@Override
	public void run() throws Exception {
		file = Util.loadFileFromResources("adventofcode2019/day03.txt");
		lines = Files.readAllLines(file.toPath());
		System.out.println(findFewestCombinedSteps(lines));
	}

	private int findFewestCombinedSteps(List<String> lines) {
		Map<Coordinate, Integer> firstWire = traceWire(lines.get(0));
		Map<Coordinate, Integer> secondWire = traceWire(lines.get(1));
		int minSteps = Integer.MAX_VALUE;
		for (Coordinate c : firstWire.keySet()) {
			if (secondWire.containsKey(c)) {
				minSteps = Math.min(minSteps, firstWire.get(c) + secondWire.get(c));
			}
		}
		return minSteps;
	}

	private Map<Coordinate, Integer> traceWire(String wire) {
		Map<Coordinate, Integer> visited = new HashMap<>();
		Coordinate current = new Coordinate(0, 0);
		int steps = 0;
		for (String move : wire.split(",")) {
			String direction = String.valueOf(move.charAt(0));
			int distance = Integer.parseInt(move.substring(1));
			for (int i = 0; i < distance; i++) {
				current = step(current, direction);
				steps++;
				visited.putIfAbsent(current, steps);
			}
		}
		return visited;
	}

	private Coordinate step(Coordinate start, String direction) {
		Coordinate end = new Coordinate(start.x, start.y);
		switch (direction) {
			case "U" -> end.y += 1;
			case "D" -> end.y -= 1;
			case "L" -> end.x -= 1;
			case "R" -> end.x += 1;
		}
		return end;
	}
}
