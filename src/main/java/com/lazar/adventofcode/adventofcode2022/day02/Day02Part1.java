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
	private static final ShapeType SHAPE_ROCK = new ShapeRock();
	private static final ShapeType SHAPE_PAPER = new ShapePaper();
	private static final ShapeType SHAPE_SCISSORS = new ShapeScissors();
	private interface ShapeType{
	}
	private static final class ShapeRock implements ShapeType{
		public final String name = "ROCK";
		public final int value = 1;
	}
	private static final class ShapePaper implements ShapeType{
		public final String name = "PAPER";
		public final int value = 2;
	}
	private static final class ShapeScissors implements ShapeType{
		public final String name = "SCISSORS";
		public final int value = 3;
	}
	private class Shape{
		public String shapeString;
		public ShapeType shapeType;

		public Shape(String shapeString){
			setShape(shapeString);
		}
		public void setShape(String shapeString){
			this.shapeString = shapeString;
			switch (shapeString){
				case "A", "X" -> {
					shapeType = SHAPE_ROCK;
				}
				case "B", "Y" -> {
					shapeType = SHAPE_PAPER;
				}
				case "C", "Z" -> {
					shapeType = SHAPE_SCISSORS;
				}
			}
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
		int current = 0;
		Shape playerShape;
		Shape opponentShape;
		String[] parts;
		for(String line : lines){
			parts = line.split(" ");
			playerShape = new Shape(parts[1]);
			opponentShape = new Shape(parts[0]);
			if(playerShape.shapeType instanceof ShapeRock playerShapeRock && opponentShape.shapeType instanceof ShapeRock){
				current = playerShapeRock.value + RoundResult.DRAW;
			}
			else if(playerShape.shapeType instanceof ShapeRock playerShapeRock && opponentShape.shapeType instanceof ShapePaper){
				current = playerShapeRock.value + RoundResult.LOSE;
			}
			else if(playerShape.shapeType instanceof ShapeRock playerShapeRock && opponentShape.shapeType instanceof ShapeScissors){
				current = playerShapeRock.value + RoundResult.WIN;
			}
			else if(playerShape.shapeType instanceof ShapePaper playerShapePaper && opponentShape.shapeType instanceof ShapeRock){
				current = playerShapePaper.value + RoundResult.WIN;
			}
			else if(playerShape.shapeType instanceof ShapePaper playerShapePaper && opponentShape.shapeType instanceof ShapePaper){
				current = playerShapePaper.value + RoundResult.DRAW;
			}
			else if(playerShape.shapeType instanceof ShapePaper playerShapePaper && opponentShape.shapeType instanceof ShapeScissors){
				current = playerShapePaper.value + RoundResult.LOSE;
			}
			else if(playerShape.shapeType instanceof ShapeScissors playerShapeScissors && opponentShape.shapeType instanceof ShapeRock){
				current = playerShapeScissors.value + RoundResult.LOSE;
			}
			else if(playerShape.shapeType instanceof ShapeScissors playerShapeScissors && opponentShape.shapeType instanceof ShapePaper){
				current = playerShapeScissors.value + RoundResult.WIN;
			}
			else if(playerShape.shapeType instanceof ShapeScissors playerShapeScissors && opponentShape.shapeType instanceof ShapeScissors){
				current = playerShapeScissors.value + RoundResult.DRAW;
			}
			total += current;
		}
		return total;
	}
}
