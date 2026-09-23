package com.lazar.adventofcode.adventofcode2016.day04;

import com.lazar.adventofcode.core.App;
import com.lazar.adventofcode.util.Util;

import java.io.File;
import java.nio.file.Files;
import java.util.*;
public class Day04Part1 implements App {
	private File file;
	private List<String> lines;
	@Override
	public void run() throws Exception {
		file = Util.loadFileFromResources("adventofcode2016/day04.txt");
		lines = Files.readAllLines(file.toPath());
		System.out.println(findSumOfRealRoomIds(lines));
	}
	private int findSumOfRealRoomIds(List<String> lines) {
		int sum = 0;

		for (String line : lines) {

			Map<Character, Integer> frequencyMap = new HashMap<>();

			String[] parts = line.split("-");
			int last = parts.length - 1;

			for (int i = 0; i < last; i++) {
				for (char c : parts[i].toCharArray()) {
					frequencyMap.put(c, frequencyMap.getOrDefault(c, 0) + 1);
				}
			}

			PriorityQueue<Map.Entry<Character, Integer>> maxHeap =
				new PriorityQueue<>(
					(a, b) -> {
						int frequencyComparison =
							Integer.compare(b.getValue(), a.getValue());

						if (frequencyComparison != 0) {
							return frequencyComparison;
						}

						return Character.compare(a.getKey(), b.getKey());
					}
				);

			maxHeap.addAll(frequencyMap.entrySet());

			StringBuilder actualFrequenciesStringBuilder =
				new StringBuilder();

			for (int i = 0; i < 5; i++) {
				if (!maxHeap.isEmpty()) {
					actualFrequenciesStringBuilder
						.append(maxHeap.poll().getKey());
				}
			}

			String actualFrequencies =
				actualFrequenciesStringBuilder.toString();

			String lastPart = parts[last];

			int openBracketIndex = lastPart.indexOf('[');

			int code = Integer.parseInt(
				lastPart.substring(0, openBracketIndex)
			);

			String givenFrequencies =
				lastPart.substring(
					openBracketIndex + 1,
					lastPart.length() - 1
				);

			if (actualFrequencies.equals(givenFrequencies)) {
				sum += code;
			}
		}

		return sum;
	}
}
