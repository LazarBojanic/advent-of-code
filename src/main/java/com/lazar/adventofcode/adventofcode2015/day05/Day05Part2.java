package com.lazar.adventofcode.adventofcode2015.day05;

import com.lazar.adventofcode.core.App;
import com.lazar.adventofcode.util.Util;

import java.io.File;
import java.nio.file.Files;
import java.util.*;

public class Day05Part2 implements App {
	private File file;
	private List<String> lines;

	@Override
	public void run() throws Exception {
		file = Util.loadFileFromResources("adventofcode2015/day05.txt");
		lines = Files.readAllLines(file.toPath());
		System.out.println(findNiceStrings(lines).size());
	}

	private List<String> findNiceStrings(List<String> lines) {
		List<String> niceStrings = new ArrayList<>();

		for (String line : lines) {
			boolean rule1 = false;
			boolean rule2 = false;

			Map<String, Integer> pairOccurrences = new HashMap<>();

			for (int i = 0; i < line.length(); i++) {
				Character prev;
				Character current = line.charAt(i);
				Character next;

				if (i > 0) {
					prev = line.charAt(i - 1);
					String pair = "" + prev + current;

					if (pairOccurrences.containsKey(pair)) {
						int firstIndex = pairOccurrences.get(pair);
						if (i - 1 - firstIndex >= 2) {
							rule1 = true;
						}
					}
					else {
						pairOccurrences.put(pair, i - 1);
					}

					if (i < line.length() - 1) {
						next = line.charAt(i + 1);
						if (prev.equals(next)) {
							rule2 = true;
						}
					}
				}
			}

			boolean niceString = rule1 && rule2;
			System.out.println(line + ": " + niceString);

			if (niceString) {
				niceStrings.add(line);
			}
		}

		return niceStrings;
	}
}
