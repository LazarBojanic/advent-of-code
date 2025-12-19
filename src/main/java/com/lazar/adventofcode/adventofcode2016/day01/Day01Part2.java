package com.lazar.adventofcode.adventofcode2016.day01;

import com.lazar.adventofcode.core.App;
import com.lazar.adventofcode.util.Util;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.File;
import java.nio.file.Files;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Day01Part2 implements App {

	@Data
	@NoArgsConstructor
	@AllArgsConstructor
	public class Coordinate{
		private int x;
		private int y;
	}

	public enum Direction{
		UP,
		DOWN,
		LEFT,
		RIGHT
	}

	private File file;
	private String input;
	private List<String> moves;
	private Coordinate destination;
	private Integer distance;
	private Map<Coordinate, Integer> visitedCoordinates;

	private boolean foundFirstRevisit = false;

	@Override
	public void run() throws Exception {
		file = Util.loadFileFromResources("adventofcode2016/day01.txt");
		input = Files.readString(file.toPath());
		moves = Arrays.asList(input.split(", "));
		visitedCoordinates = new HashMap<>();
		destination = findDestination(moves);
		distance = Math.abs(destination.getX()) + Math.abs(destination.getY());
		System.out.println(distance);
	}

	private Coordinate findDestination(List<String> moves){
		Coordinate current = new Coordinate(0, 0);
		Direction currentDirection = Direction.UP;

		visitedCoordinates.put(current, 1);

		for(String move : moves){
			String turn = move.substring(0, 1);
			Integer step = Integer.parseInt(move.substring(1));

			currentDirection = turn(currentDirection, turn);
			current = step(current, step, currentDirection);

			if(foundFirstRevisit){
				return current;
			}
		}
		return current;
	}

	private Direction turn(Direction currentDirection, String turn){
		if(turn.equals("L")){
			if(currentDirection == Direction.UP){
				return Direction.LEFT;
			}
			else if(currentDirection == Direction.DOWN){
				return Direction.RIGHT;
			}
			else if(currentDirection == Direction.LEFT){
				return Direction.DOWN;
			}
			else{
				return Direction.UP;
			}
		}
		else {
			if(currentDirection == Direction.UP){
				return Direction.RIGHT;
			}
			else if(currentDirection == Direction.DOWN){
				return Direction.LEFT;
			}
			else if(currentDirection == Direction.LEFT){
				return Direction.UP;
			}
			else{
				return Direction.DOWN;
			}
		}
	}

	private Coordinate step(Coordinate current, Integer step, Direction direction){
		Coordinate dest = new Coordinate(current.getX(), current.getY());

		for(int i = 0; i < step; i++){
			if(direction == Direction.UP){
				dest = new Coordinate(dest.getX(), dest.getY() + 1);
			}
			else if(direction == Direction.DOWN){
				dest = new Coordinate(dest.getX(), dest.getY() - 1);
			}
			else if(direction == Direction.LEFT){
				dest = new Coordinate(dest.getX() - 1, dest.getY());
			}
			else{
				dest = new Coordinate(dest.getX() + 1, dest.getY());
			}

			visitedCoordinates.put(dest, visitedCoordinates.getOrDefault(dest, 0) + 1);

			if(visitedCoordinates.get(dest) == 2){
				foundFirstRevisit = true;
				return dest;
			}
		}
		return dest;
	}
}
