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

public class Day03Part2 implements App {
	@Data
	@NoArgsConstructor
	@AllArgsConstructor
	public class Coordinate {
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

	private Set<Coordinate> processDirections(String directions) {
		Set<Coordinate> coordinateSet = new HashSet<>();
		Coordinate currentSantaCoordinate = new Coordinate(0, 0);
		Coordinate currentRoboSantaCoordinate = new Coordinate(0, 0);
		for (int i = 0; i < directions.length(); i += 2) {
			char santaDirection = directions.charAt(i);
			char roboSantaDirection = directions.charAt(i + 1);
			switch(santaDirection){
				case '^':
					currentSantaCoordinate = new Coordinate(currentSantaCoordinate.getX(), currentSantaCoordinate.getY() + 1);
					break;
				case 'v':
					currentSantaCoordinate = new Coordinate(currentSantaCoordinate.getX(), currentSantaCoordinate.getY() - 1);
					break;
				case '<':
					currentSantaCoordinate = new Coordinate(currentSantaCoordinate.getX() - 1, currentSantaCoordinate.getY());
					break;
				case '>':
					currentSantaCoordinate = new Coordinate(currentSantaCoordinate.getX() + 1, currentSantaCoordinate.getY());
					break;
				default:
					break;
			}
			switch(roboSantaDirection){
				case '^':
					currentRoboSantaCoordinate = new Coordinate(currentRoboSantaCoordinate.getX(), currentRoboSantaCoordinate.getY() + 1);
					break;
				case 'v':
					currentRoboSantaCoordinate = new Coordinate(currentRoboSantaCoordinate.getX(), currentRoboSantaCoordinate.getY() - 1);
					break;
				case '<':
					currentRoboSantaCoordinate = new Coordinate(currentRoboSantaCoordinate.getX() - 1, currentRoboSantaCoordinate.getY());
					break;
				case '>':
					currentRoboSantaCoordinate = new Coordinate(currentRoboSantaCoordinate.getX() + 1, currentRoboSantaCoordinate.getY());
					break;
				default:
					break;
			}
			coordinateSet.add(currentSantaCoordinate);
			coordinateSet.add(currentRoboSantaCoordinate);
		}
		return coordinateSet;
	}
}
