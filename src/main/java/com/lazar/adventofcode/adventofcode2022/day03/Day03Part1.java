package com.lazar.adventofcode.adventofcode2022.day03;

import com.lazar.adventofcode.core.App;
import com.lazar.adventofcode.util.Util;

import java.io.File;
import java.nio.file.Files;
import java.util.HashSet;
import java.util.List;
public class Day03Part1 implements App {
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
		int half = 0;
		String first = "";
		String second = "";
		int len = 0;
		int ascii = 0;
		HashSet<Character> seen;
		for (String line : lines){
			len = line.length();
			half = len / 2;
			first = line.substring(0, half);
			second = line.substring(half, len);
			seen = new HashSet<>();
			for(char firstChar : first.toCharArray()){
				seen.add(firstChar);
			}
			for(char secondChar : second.toCharArray()){
				if(seen.contains(secondChar)){
					ascii = secondChar;
					break;
				}
			}
			if(ascii >= 65 && ascii <= 90){
				ascii -= 38;
			}
			else if (ascii >= 97 && ascii <= 122){
				ascii -= 96;
			}
			sum += ascii;
		}
		return sum;
	}
}
