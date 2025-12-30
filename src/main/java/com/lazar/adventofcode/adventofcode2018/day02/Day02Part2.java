package com.lazar.adventofcode.adventofcode2018.day02;

import com.lazar.adventofcode.core.App;
import com.lazar.adventofcode.util.Timer;
import com.lazar.adventofcode.util.Util;

import java.io.File;
import java.nio.file.Files;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Day02Part2 implements App {
	private File file;
	private List<String> lines;

	@Override
	public void run() throws Exception {
		file = Util.loadFileFromResources("adventofcode2018/day02.txt");
		lines = Files.readAllLines(file.toPath());
		Timer timer = new Timer();
		timer.start();
		System.out.println(findCommonStringFaster(lines));
		timer.stop();
		System.out.println(timer);
	}

	//My solution
	private String findCommonString(List<String> lines) {
		int idLength = lines.getFirst().length();
		int[] differences = new int[idLength];
		int different = 0;
		for (int i = 0; i < lines.size(); i++) {
			for (int j = i + 1; j < lines.size(); j++) {
				String firstId = lines.get(i);
				String secondId = lines.get(j);
				different = 0;
				for (int k = 0; k < idLength; k++) {
					if (firstId.charAt(k) != secondId.charAt(k)) {
						differences[k] = 1;
						different++;
					}
					else {
						differences[k] = 0;
					}
					if (different > 1) {
						break;
					}
				}
				if (different == 1) {
					StringBuilder stringBuilder = new StringBuilder();
					for (int d = 0; d < idLength; d++) {
						if (differences[d] == 0) {
							stringBuilder.append(firstId.charAt(d));
						}
					}
					return stringBuilder.toString();
				}
			}
		}
		return "";
	}

	//Faster solution
	private String findCommonStringFaster(List<String> lines) {
		int idLength = lines.getFirst().length();
		for (int i = 0; i < idLength; i++) {
			Set<String> seen = new HashSet<>();
			for (String id : lines) {
				String reduced = id.substring(0, i) + id.substring(i + 1);
				if (!seen.add(reduced)) {
					return reduced;
				}
			}
		}
		return "";
	}
}
