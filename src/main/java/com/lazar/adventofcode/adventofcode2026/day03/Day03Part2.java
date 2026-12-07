package com.lazar.adventofcode.adventofcode2026.day03;

import com.lazar.adventofcode.core.App;
import com.lazar.adventofcode.util.Util;

import java.io.File;
import java.nio.file.Files;
import java.util.List;

public class Day03Part2 implements App {
	private File file;
	private List<String> lines;
	@Override
	public void run() throws Exception {
		file = Util.loadFileFromResources("adventofcode2026/day03.txt");
		lines = Files.readAllLines(file.toPath());
		int numberOfSquares = findNumberOfSquares(lines);
		System.out.println(numberOfSquares);
	}
	private int findNumberOfSquares(List<String> lines){
		int res = 0;
		int lengthX = lines.getFirst().length();
		int lengthY = lines.size();
		for(int i = 0; i < lengthX - 1; i++){
			for(int j = 0; j < lengthY - 1; j++){
				res += findNumberOfSquaresForPoint(lines, lengthX, lengthY, i, j);
			}
		}
		return res;
	}
	private int findNumberOfSquaresForPoint(List<String> lines, int lengthX, int lengthY, int currentX, int currentY){
		int res = 0;
		int topLeftX = currentX;
		int topLeftY = currentY;
		for(int bottomLeftX = 0; bottomLeftX <= topLeftX; bottomLeftX++){
			for(int bottomLeftY = topLeftY + 1; bottomLeftY < lengthY; bottomLeftY++){
				int deltaX = bottomLeftY - topLeftY;
				int deltaY = topLeftX - bottomLeftX;
				int topRightX = topLeftX + deltaX;
				int topRightY = topLeftY + deltaY;
				int bottomRightX = bottomLeftX + deltaX;
				int bottomRightY = bottomLeftY + deltaY;
				if(topRightX < lengthX && topRightY < lengthY && bottomRightX < lengthX && bottomRightY < lengthY){
					char topLeft = lines.get(topLeftY).charAt(topLeftX);
					char bottomLeft = lines.get(bottomLeftY).charAt(bottomLeftX);
					char bottomRight = lines.get(bottomRightY).charAt(bottomRightX);
					char topRight = lines.get(topRightY).charAt(topRightX);
					if(topLeft == '#' && bottomLeft == '#' && bottomRight == '#' && topRight == '#'){
						res++;
					}
				}
			}
		}
		return res;
	}
}
