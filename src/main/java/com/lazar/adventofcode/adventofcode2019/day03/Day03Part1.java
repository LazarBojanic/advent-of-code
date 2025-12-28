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
		public int distance(){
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
	private int findShortestDistanceToIntersection(List<String> lines){
		Set<Coordinate> firstWireCoordinates = new HashSet<>();
		Set<Coordinate> secondWireCoordinates = new HashSet<>();
		Coordinate currentCoordinate = new Coordinate(0, 0);
		String[] firstWireMoves = lines.get(0).split(",");
		String[] secondWireMoves = lines.get(1).split(",");
		for(String move : firstWireMoves){
			currentCoordinate = move(currentCoordinate, move, firstWireCoordinates);
		}
		currentCoordinate = new Coordinate(0, 0);
		for(String move : secondWireMoves){
			currentCoordinate = move(currentCoordinate, move, secondWireCoordinates);
		}
		int minDistance = Integer.MAX_VALUE;
		for(Coordinate coordinate : firstWireCoordinates){
			if(secondWireCoordinates.contains(coordinate)){
				if(coordinate.distance() != 0){
					minDistance = Math.min(minDistance, coordinate.distance());
				}
			}
		}
		return minDistance;
	}

	private Coordinate move(Coordinate start, String move, Set<Coordinate> coordinates){
		Coordinate end = new Coordinate(start.x, start.y);
		String direction = String.valueOf(move.charAt(0));
		int distance = Integer.parseInt(move.substring(1));
		for(int i = 0; i < distance; i++){
			end = step(end, direction);
			coordinates.add(end);
		}
		return end;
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
