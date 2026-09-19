package com.lazar.adventofcode.adventofcode2022.day03;

import com.lazar.adventofcode.core.App;
import com.lazar.adventofcode.util.Util;

import java.io.File;
import java.nio.file.Files;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
public class Day03Part2 implements App {
	private File file;
	private List<String> lines;
	@Override
	public void run() throws Exception {
		file = Util.loadFileFromResources("adventofcode2022/day03.txt");
		lines = Files.readAllLines(file.toPath());
		long sumOfPriorities = findSumOfPriorities(lines);
		System.out.println(sumOfPriorities);
	}
	private long findSumOfPriorities(List<String> lines){
		long sum = 0;
		int ascii = 0;
		Map<Character, Integer> seenInGroup = new HashMap<>();
		HashSet<Character> seenInLine;
		for (String line : lines){
			seenInLine = new HashSet<>();
			for(char c : line.toCharArray()){
				if(!seenInLine.contains(c)){
					seenInLine.add(c);
					Integer occurrences = seenInGroup.getOrDefault(c, 0) + 1;
					seenInGroup.put(c, occurrences);
					if(occurrences == 3){
						ascii = c;
						if(ascii >= 65 && ascii <= 90){
							ascii -= 38;
						}
						else if (ascii >= 97 && ascii <= 122){
							ascii -= 96;
						}
						sum += ascii;
						seenInGroup = new HashMap<>();
						break;
					}
				}
			}

		}
		return sum;
	}
}
