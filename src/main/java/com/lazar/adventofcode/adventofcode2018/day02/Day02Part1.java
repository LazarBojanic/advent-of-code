package com.lazar.adventofcode.adventofcode2018.day02;

import com.lazar.adventofcode.core.App;
import com.lazar.adventofcode.util.Util;

import java.io.File;
import java.nio.file.Files;
import java.util.List;

public class Day02Part1 implements App {
	private File file;
	private List<String> lines;
	@Override
	public void run() throws Exception {
		file = Util.loadFileFromResources("adventofcode2018/day02.txt");
		lines = Files.readAllLines(file.toPath());
		System.out.println(findChecksum(lines));
	}
	private long findChecksum(List<String> lines) {
		long numTwice = 0;
		long numThrice = 0;
		for(String line : lines){
			int[] charCounts = new int[26];
			boolean hasTwice = false;
			boolean hasThrice = false;
			for(char c : line.toCharArray()){
				charCounts[c - 'a']++;
			}
			for(int count : charCounts){
				if(count == 2){
					hasTwice = true;
				}
				if(count == 3){
					hasThrice = true;
				}
			}
			if(hasTwice){
				numTwice++;
			}
			if(hasThrice){
				numThrice++;
			}
		}
		return numTwice * numThrice;
	}

}
