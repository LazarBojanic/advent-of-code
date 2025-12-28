package com.lazar.adventofcode.adventofcode2019.day03;

import com.lazar.adventofcode.core.App;
import com.lazar.adventofcode.util.Util;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.File;
import java.nio.file.Files;
import java.util.*;

public class Day03Part1 implements App {
	@Data
	@NoArgsConstructor
	@AllArgsConstructor
	public static class Coordinate {
		public int x;
		public int y;

		public int distance() {
			return Math.abs(x) + Math.abs(y);
		}
	}

	private File file;
	private List<String> lines;

	@Override
	public void run() throws Exception {
		file = Util.loadFileFromResources("adventofcode2019/day03.txt");
		lines = Files.readAllLines(file.toPath());
		System.out.println(findShortestDistanceToIntersection(lines));
	}

	private int findShortestDistanceToIntersection(List<String> lines) {
		Set<Coordinate> firstWire = traceWire(lines.get(0));
		Set<Coordinate> secondWire = traceWire(lines.get(1));
		int minDistance = Integer.MAX_VALUE;
		for (Coordinate c : firstWire) {
			if (secondWire.contains(c)) {
				int distance = c.distance();
				if (distance != 0) {
					minDistance = Math.min(minDistance, distance);
				}
			}
		}
		return minDistance;
	}

	private Set<Coordinate> traceWire(String wire) {
		Set<Coordinate> visited = new HashSet<>();
		Coordinate current = new Coordinate(0, 0);
		for (String move : wire.split(",")) {
			String direction = String.valueOf(move.charAt(0));
			int distance = Integer.parseInt(move.substring(1));
			for (int i = 0; i < distance; i++) {
				current = step(current, direction);
				visited.add(current);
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