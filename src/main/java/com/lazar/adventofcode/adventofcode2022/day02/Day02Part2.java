package com.lazar.adventofcode.adventofcode2022.day02;

import com.lazar.adventofcode.core.App;
import com.lazar.adventofcode.util.Util;

import java.io.File;
import java.nio.file.Files;
import java.util.List;
public class Day02Part2 implements App {
	private File file;
	private List<String> lines;
	private interface RoundResult{
		int LOSE = 0;
		int DRAW = 3;
		int WIN = 6;
	}
	private static int outcomePoints;
	private enum Shape {
		ROCK(1),
		PAPER(2),
		SCISSORS(3);

		public final int value;

		Shape(int value) { this.value = value; }

		public static Shape fromString(String str) {
			return switch (str) {
				case "A" -> ROCK;
				case "B" -> PAPER;
				case "C" -> SCISSORS;
				default -> throw new IllegalArgumentException("Unknown shape: " + str);
			};
		}
		public static Shape findShapeForOutcome(String outcome, Shape shape) {
			switch (outcome){
				case "X" -> {
					outcomePoints = RoundResult.LOSE;
					switch (shape){
						case ROCK -> {
							return SCISSORS;
						}
						case PAPER -> {
							return ROCK;
						}
						case SCISSORS -> {
							return PAPER;
						}
					}
				}
				case "Y" -> {
					outcomePoints = RoundResult.DRAW;
					switch (shape){
						case ROCK -> {
							return ROCK;
						}
						case PAPER -> {
							return PAPER;
						}
						case SCISSORS -> {
							return SCISSORS;
						}
					}
				}
				case "Z" -> {
					outcomePoints = RoundResult.WIN;
					switch (shape){
						case ROCK -> {
							return PAPER;
						}
						case PAPER -> {
							return SCISSORS;
						}
						case SCISSORS -> {
							return ROCK;
						}
					}
				}
			}
			return shape;
		}
	}
	@Override
	public void run() throws Exception {
		file = Util.loadFileFromResources("adventofcode2022/day02.txt");
		lines = Files.readAllLines(file.toPath());
		long total = findTotalScore(lines);
		System.out.println(total);
	}
	private long findTotalScore(List<String> lines){
		long total = 0;
		Shape playerShape;
		Shape opponentShape;
		String outcome;
		String[] parts;
		for(String line : lines){
			parts = line.split(" ");
			outcome = parts[1];
			opponentShape = Shape.fromString(parts[0]);
			playerShape = Shape.findShapeForOutcome(outcome, opponentShape);
			total += playerShape.value + outcomePoints;
		}
		return total;
	}
}
