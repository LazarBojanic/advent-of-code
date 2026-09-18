package com.lazar.adventofcode.adventofcode2022.day01;

import com.lazar.adventofcode.core.App;
import com.lazar.adventofcode.util.Util;

import java.io.File;
import java.nio.file.Files;
import java.util.List;
import java.util.PriorityQueue;
public class Day01Part2 implements App {
	private File file;
	private List<String> lines;
	@Override
	public void run() throws Exception {
		file = Util.loadFileFromResources("adventofcode2022/day01.txt");
		lines = Files.readAllLines(file.toPath());
		long sumOfMaxThreeCalories = findSumOfMaxThreeCalories(lines);
		System.out.println(sumOfMaxThreeCalories);
	}
	private long findSumOfMaxThreeCalories(List<String> lines){
		PriorityQueue<Long> priorityQueue = new PriorityQueue<>();
		long currentCalories = 0;
		long res = 0;
		for(String line : lines){
			if(line.isEmpty()){
				priorityQueue.add(currentCalories);
				if(priorityQueue.size() > 3){
					priorityQueue.poll();
				}
				currentCalories = 0;
			}
			else{
				currentCalories += Long.parseLong(line);
			}
		}
		for(long calories : priorityQueue){
			res += calories;
		}
		return res;
	}
}
