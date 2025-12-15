package com.lazar.adventofcode.adventofcode2025.day04;

import com.lazar.adventofcode.core.App;
import com.lazar.adventofcode.util.Util;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.File;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.List;

public class Day04Part2 implements App {
	private File file;
	private String[][] shelf;
	private List<String> lines;

	@Override
	public void run() throws Exception {
		file = Util.loadFileFromResources("adventofcode2025/day04.txt");
		lines = Files.readAllLines(file.toPath());

		shelf = new String[lines.size()][lines.getFirst().length()];
		for(int i = 0; i < lines.size(); i++){
			for(int j = 0; j < lines.getFirst().length(); j++){
				shelf[i][j] = String.valueOf(lines.get(i).charAt(j));
			}
		}

		int removed = remove(shelf);
		System.out.println(removed);
	}
	@Data
	@NoArgsConstructor
	@AllArgsConstructor
	private class Coord{
		int row;
		int col;
	}
	private int remove(String[][] shelf){
		List<Coord> accessible;
		int removed = 0;
		do{
			accessible = findAccessible(shelf);
			for(Coord coord : accessible){
				shelf[coord.row][coord.col] = ".";
				removed++;
			}
		}
		while(!accessible.isEmpty());
		Util.printMatrix(shelf);
		return removed;
	}
	private List<Coord> findAccessible(String[][] shelf){
		int upBoundary = 0;
		int downBoundary = shelf.length - 1;
		int leftBoundary = 0;
		int rightBoundary = shelf[0].length - 1;
		List<Coord> accessible = new ArrayList<>();

		for(int row = 0; row < shelf.length; row++){
			for(int col = 0; col < shelf[row].length; col++){
				if(shelf[row][col].equals("@")){
					int numAdjacent = 0;
					int currentUpRow = row - 1;
					int currentUpCol = col;

					int currentDownRow = row + 1;
					int currentDownCol = col;

					int currentLeftRow = row;
					int currentLeftCol = col - 1;

					int currentRightRow = row;
					int currentRightCol = col + 1;

					//Up slot
					if(currentUpRow >= upBoundary){
						if(shelf[currentUpRow][currentUpCol].equals("@")){
							numAdjacent++;
						}
					}
					//Down slot
					if(currentDownRow <= downBoundary){
						if(shelf[currentDownRow][currentDownCol].equals("@")){
							numAdjacent++;
						}
					}
					//Left slot
					if(currentLeftCol >= leftBoundary){
						if(shelf[currentLeftRow][currentLeftCol].equals("@")){
							numAdjacent++;
						}
					}
					//Right slot
					if(currentRightCol <= rightBoundary){
						if(shelf[currentRightRow][currentRightCol].equals("@")){
							numAdjacent++;
						}
					}
					//Up-Left slot
					if(currentUpRow >= upBoundary && currentLeftCol >= leftBoundary){
						if(shelf[currentUpRow][currentLeftCol].equals("@")){
							numAdjacent++;
						}
					}
					//Up-right slot
					if(currentUpRow >= upBoundary && currentRightCol <= rightBoundary){
						if(shelf[currentUpRow][currentRightCol].equals("@")){
							numAdjacent++;
						}
					}
					//Down-left slot
					if(currentDownRow <= downBoundary && currentLeftCol >= leftBoundary){
						if(shelf[currentDownRow][currentLeftCol].equals("@")){
							numAdjacent++;
						}
					}
					//Down-right slot
					if(currentDownRow <= downBoundary && currentRightCol <= rightBoundary){
						if(shelf[currentDownRow][currentRightCol].equals("@")){
							numAdjacent++;
						}
					}
					if(numAdjacent < 4){
						accessible.add(new Coord(row, col));
					}
				}
			}
		}
		return accessible;
	}


}
