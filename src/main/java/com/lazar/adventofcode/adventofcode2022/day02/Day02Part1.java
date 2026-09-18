package com.lazar.adventofcode.adventofcode2022.day02;

import com.lazar.adventofcode.core.App;
import com.lazar.adventofcode.util.Util;

import java.io.File;
import java.nio.file.Files;
import java.util.List;
public class Day02Part1 implements App {
	private File file;
	private List<String> lines;
	private interface RoundResult{
		int LOSE = 0;
		int DRAW = 3;
		int WIN = 6;
	}
	private enum Shape {
		ROCK(1) {
			@Override
			public int playAgainst(Shape opponent) {
				return switch (opponent) {
					case ROCK     -> RoundResult.DRAW;
					case PAPER    -> RoundResult.LOSE;
					case SCISSORS -> RoundResult.WIN;
				};
			}
		},
		PAPER(2) {
			@Override
			public int playAgainst(Shape opponent) {
				return switch (opponent) {
					case ROCK     -> RoundResult.WIN;
					case PAPER    -> RoundResult.DRAW;
					case SCISSORS -> RoundResult.LOSE;
				};
			}
		},
		SCISSORS(3) {
			@Override
			public int playAgainst(Shape opponent) {
				return switch (opponent) {
					case ROCK     -> RoundResult.LOSE;
					case PAPER    -> RoundResult.WIN;
					case SCISSORS -> RoundResult.DRAW;
				};
			}
		};

		public final int value;

		Shape(int value) { this.value = value; }

		public abstract int playAgainst(Shape opponent);

		public static Shape fromString(String str) {
			return switch (str) {
				case "A", "X" -> ROCK;
				case "B", "Y" -> PAPER;
				case "C", "Z" -> SCISSORS;
				default -> throw new IllegalArgumentException("Unknown shape: " + str);
			};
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
		String[] parts;
		for(String line : lines){
			parts = line.split(" ");
			playerShape = Shape.fromString(parts[1]);
			opponentShape = Shape.fromString(parts[0]);
			total += playerShape.value + playerShape.playAgainst(opponentShape);
		}
		return total;
	}
}
