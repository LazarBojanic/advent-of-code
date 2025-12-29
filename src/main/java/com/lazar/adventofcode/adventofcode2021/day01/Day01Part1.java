package com.lazar.adventofcode.adventofcode2021.day01;

import com.lazar.adventofcode.core.App;
import com.lazar.adventofcode.util.Util;

import java.io.File;
import java.nio.file.Files;
import java.util.List;

public class Day01Part1 implements App {
	private File file;
	private List<String> lines;
	@Override
	public void run() throws Exception {
		file = Util.loadFileFromResources("adventofcode2021/day01.txt");
		lines = Files.readAllLines(file.toPath());
		System.out.println(getNumberOfIncreasedMeasurements(lines));
	}
	private int getNumberOfIncreasedMeasurements(List<String> lines) {
		int res = 0;
		int previousMeasurement = Integer.parseInt(lines.getFirst());
		for(int i = 1; i < lines.size(); i++){
			int currentMeasurement = Integer.parseInt(lines.get(i));
			if(currentMeasurement >= previousMeasurement){
				res++;
			}
			previousMeasurement = currentMeasurement;
		}
		return res;
	}
}
