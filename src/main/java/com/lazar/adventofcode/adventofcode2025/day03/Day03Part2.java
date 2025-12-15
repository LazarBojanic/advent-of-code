package com.lazar.adventofcode.adventofcode2025.day03;

import com.lazar.adventofcode.core.App;
import com.lazar.adventofcode.util.Util;

import java.io.File;
import java.nio.file.Files;
import java.util.List;

public class Day03Part2 implements App {
	private List<String> lines;
	@Override
	public void run() throws Exception {
		File file = Util.loadFileFromResources("adventofcode2025/day03.txt");
		lines = Files.readAllLines(file.toPath());
		Long sum = 0L;
		for(String line: lines){
			String maxVoltage = findMaxVoltage(line, 12);
			System.out.println(maxVoltage);
			sum += Long.parseLong(maxVoltage);
		}
		System.out.println("Sum: " + sum);
	}
	private String findMaxVoltage(String bank, int k){
		int bankLength = bank.length();
		String maxVoltage = "";
		int currentDigit;
		int maxDigit;
		int lastIndex = 0;
		for(int i = k; i > 0; i--){
			maxDigit = 0;
			for(int j = lastIndex; j < bankLength - i + 1; j++){
				currentDigit = Integer.parseInt(String.valueOf(bank.charAt(j)));
				if(currentDigit > maxDigit){
					maxDigit = currentDigit;
					lastIndex = j + 1;
				}
			}
			maxVoltage = maxVoltage.concat(String.valueOf(maxDigit));
		}
		return maxVoltage;
	}
}
