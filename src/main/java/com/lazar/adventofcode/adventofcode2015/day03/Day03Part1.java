package com.lazar.adventofcode.adventofcode2015.day03;

import com.lazar.adventofcode.core.App;
import com.lazar.adventofcode.util.Util;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.File;
import java.nio.file.Files;
import java.util.HashSet;
import java.util.Set;

public class Day03Part1 implements App {
	@Data
	@NoArgsConstructor
	@AllArgsConstructor
	public class Coordinate{
		public int x;
		public int y;
	}
	private File file;
	private String directions;
	private Set<Coordinate> coordinateSet;
	@Override
	public void run() throws Exception {
		file = Util.loadFileFromResources("adventofcode2015/day03.txt");
		directions = Files.readString(file.toPath());
		System.out.println(processDirections(directions).size());
	}
	private Set<Coordinate> processDirections(String directions){
		Set<Coordinate> coordinateSet = new HashSet<>();
		Coordinate currentCoordinate = new Coordinate(0, 0);
		for(Character direction: directions.toCharArray()){
			switch(direction){
				case '^':
					currentCoordinate = new Coordinate(currentCoordinate.getX(), currentCoordinate.getY() + 1);
					break;
				case 'v':
					currentCoordinate = new Coordinate(currentCoordinate.getX(), currentCoordinate.getY() - 1);
					break;
				case '<':
					currentCoordinate = new Coordinate(currentCoordinate.getX() - 1, currentCoordinate.getY());
					break;
				case '>':
					currentCoordinate = new Coordinate(currentCoordinate.getX() + 1, currentCoordinate.getY());
					break;
				default:
					break;
			}
			coordinateSet.add(currentCoordinate);
		}
		return coordinateSet;
	}
}
