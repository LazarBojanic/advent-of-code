package com.lazar.adventofcode.adventofcode2017.day03;

import com.lazar.adventofcode.core.App;
import com.lazar.adventofcode.util.Util;

import java.io.File;
import java.nio.file.Files;

public class Day03Part1 implements App {
	private File file;
	private String input;

	@Override
	public void run() throws Exception {
		file = Util.loadFileFromResources("adventofcode2017/day03.txt");
		input = Files.readString(file.toPath());
		System.out.println(calculateDistance(input));
	}

	private int calculateDistance(String input) {
		int target = Integer.parseInt(input);
		int prevRing = 1;
		int currRing = 2;
		int prevRingBase = 1;
		int currRingBase = 3;
		int[] midpoints = new int[4];
		while (true) {
			int prevRingMaxNum = prevRingBase * prevRingBase;
			int currRingMaxNum = currRingBase * currRingBase;
			int currSideLength = currRing * 2;
			if(target > prevRingMaxNum && target <= currRingMaxNum) {
				for(int k = 0; k < 4; k++) {
					midpoints[k] = currRingMaxNum - currRing - currSideLength * k;
				}
				int minAxisDistance = Integer.MAX_VALUE;
				for(int k = 0; k < 4; k++) {
					minAxisDistance = Math.min(minAxisDistance, Math.abs(target - midpoints[k]));
				}
				return currRing + minAxisDistance;
			}
			prevRing += 1;
			currRing += 1;
			prevRingBase += 2;
			currRingBase += 2;
		}
	}
}
