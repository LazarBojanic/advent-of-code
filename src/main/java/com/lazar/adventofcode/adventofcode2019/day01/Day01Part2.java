package com.lazar.adventofcode.adventofcode2019.day01;

import com.lazar.adventofcode.core.App;
import com.lazar.adventofcode.util.Util;

import java.io.File;
import java.nio.file.Files;
import java.util.List;

public class Day01Part2 implements App {
	private File file;
	private List<String> lines;
	@Override
	public void run() throws Exception {
		file = Util.loadFileFromResources("adventofcode2019/day01.txt");
		lines = Files.readAllLines(file.toPath());
		System.out.println(findFuelSum(lines));
	}
	private int getFuelForModule(int mass){
		int res = (int)((float)mass / 3) - 2;
		if(res > 0){
			return res + getFuelForModule(res);
		}
		return 0;
	}
	private int findFuelSum(List<String> lines){
		int sum = 0;
		for(String line : lines){
			sum += getFuelForModule(Integer.parseInt(line));
		}
		return sum;
	}
}
