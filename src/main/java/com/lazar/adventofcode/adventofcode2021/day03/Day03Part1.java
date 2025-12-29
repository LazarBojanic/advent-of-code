package com.lazar.adventofcode.adventofcode2021.day03;

import com.lazar.adventofcode.core.App;
import com.lazar.adventofcode.util.Util;

import java.io.File;
import java.nio.file.Files;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Day03Part1 implements App {
	private File file;
	private List<String> lines;
	@Override
	public void run() throws Exception {
		file = Util.loadFileFromResources("adventofcode2021/day03.txt");
		lines = Files.readAllLines(file.toPath());
		System.out.println(calculatePowerConsumption(lines));
	}
	private int calculatePowerConsumption(List<String> lines) {
		StringBuilder gammaRateStringBuilder = new StringBuilder();
		StringBuilder epsilonRateStringBuilder = new StringBuilder();
		int totalInColumn = lines.size();
		Map<Integer, Integer> numberOfOnesForEachPosition = new HashMap<>();
		for(int i = 0; i < totalInColumn; i++){
			for(int j = 0; j < lines.get(i).length(); j++){
				if(lines.get(i).charAt(j) == '1'){
					numberOfOnesForEachPosition.put(j, numberOfOnesForEachPosition.getOrDefault(j, 0) + 1);
				}
			}
		}
		for (Map.Entry<Integer, Integer> entry : numberOfOnesForEachPosition.entrySet()) {
			int half = totalInColumn / 2;
			int currentNumberOfOnes = entry.getValue();
			int currentNumberOfZeros = totalInColumn - currentNumberOfOnes;
			if (currentNumberOfOnes >= half) {
				gammaRateStringBuilder.append("1");
				epsilonRateStringBuilder.append("0");
			}
			else if (currentNumberOfZeros >= half) {
				gammaRateStringBuilder.append("0");
				epsilonRateStringBuilder.append("1");
			}
		}
		int gammaRate = Integer.parseInt(gammaRateStringBuilder.toString(), 2);
		int epsilonRate = Integer.parseInt(epsilonRateStringBuilder.toString(), 2);
		return gammaRate * epsilonRate;
	}
}
