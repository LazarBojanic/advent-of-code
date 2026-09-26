package com.lazar.adventofcode.adventofcode2018.day03;

import com.lazar.adventofcode.core.App;
import com.lazar.adventofcode.util.Util;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.io.File;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.List;
public class Day03Part2 implements App {
	@NoArgsConstructor
	@AllArgsConstructor
	private class Rectangle{
		public int id;
		public Point topLeft;
		public Point bottomRight;
	}
	@NoArgsConstructor
	@AllArgsConstructor
	private class Point{
		public int x;
		public int y;
	}
	private File file;
	private List<String> lines;


	@Override
	public void run() throws Exception {
		file = Util.loadFileFromResources("adventofcode2018/day03.txt");
		lines = Files.readAllLines(file.toPath());
		System.out.println(findOnlyIsolatedRectangle(lines));
	}
	private List<Rectangle> loadRectangleList(List<String> lines){
		List<Rectangle> rectangleList = new ArrayList<>();
		for(String line: lines){
			String[] parts = line.split(" ");
			int id = Integer.parseInt(parts[0].substring(1));
			String paddingString = parts[2];
			String[] padding = paddingString.substring(0, paddingString.length() - 1).split(",");
			int paddingX = Integer.parseInt(padding[0]);
			int paddingY = Integer.parseInt(padding[1]);
			String dimensionsString = parts[3];
			String[] dimensions = dimensionsString.split("x");
			int dimensionX = Integer.parseInt(dimensions[0]);
			int dimensionY = Integer.parseInt(dimensions[1]);
			Point topLeft = new Point(paddingX, paddingY);
			Point bottomRight = new Point(paddingX + dimensionX, paddingY + dimensionY);
			Rectangle rectangle = new Rectangle(id, topLeft, bottomRight);
			rectangleList.add(rectangle);
		}
		return rectangleList;
	}
	private int findOnlyIsolatedRectangle(List<String> lines){
		List<Rectangle> rectangleList = loadRectangleList(lines);
		int res = 0;
		int[][] fabric = new int[1000][1000];
		for(Rectangle rectangle : rectangleList){
			for(int y = rectangle.topLeft.y; y < rectangle.bottomRight.y; y++){
				for(int x = rectangle.topLeft.x; x < rectangle.bottomRight.x; x++){
					fabric[y][x]++;
				}
			}
		}
		for(Rectangle rectangle : rectangleList){
			boolean overlaps = false;
			for(int y = rectangle.topLeft.y; y < rectangle.bottomRight.y; y++){
				for(int x = rectangle.topLeft.x; x < rectangle.bottomRight.x; x++){
					if(fabric[y][x] > 1){
						overlaps = true;
						break;
					}
				}
				if(overlaps){
					break;
				}
			}
			if(!overlaps){
				return rectangle.id;
			}
		}
		return res;
	}
}
