package com.lazar.adventofcode.adventofcode2026.day01;

import com.lazar.adventofcode.core.App;
import com.lazar.adventofcode.util.Util;

import java.io.File;
import java.nio.file.Files;
import java.util.*;

public class Day01Part1 implements App {
	private File file;
	private List<String> lines;
	@Override
	public void run() throws Exception {
		file = Util.loadFileFromResources("adventofcode2026/day01.txt");
		lines = Files.readAllLines(file.toPath());
		Long mostCommonIdsProduct = getMostCommonIdsProduct(lines);
		System.out.println(mostCommonIdsProduct);
	}

	private Long getMostCommonIdsProduct(List<String> lines){
		Map<Integer, Integer> idOccurrences = new HashMap<>();
		for(String line : lines){
			Integer id = Integer.parseInt(line);
			idOccurrences.put(id, idOccurrences.getOrDefault(id, 0) + 1);
		}
		List<Map.Entry<Integer, Integer> > list = new LinkedList<>(idOccurrences.entrySet());
		list.sort((o1, o2) -> o2.getValue().compareTo(o1.getValue()));
		return (long) list.get(0).getKey() * list.get(1).getKey() * list.get(2).getKey();
	}
}
