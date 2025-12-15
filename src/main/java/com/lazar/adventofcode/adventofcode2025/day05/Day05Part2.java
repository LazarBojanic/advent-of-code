package com.lazar.adventofcode.adventofcode2025.day05;

import com.lazar.adventofcode.core.App;
import com.lazar.adventofcode.util.Util;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.io.File;
import java.nio.file.Files;
import java.util.*;

public class Day05Part2 implements App {
	@NoArgsConstructor
	@AllArgsConstructor
	public class Range{
		public Long lowerId;
		public Long upperId;

		@Override
		public String toString() {
			return lowerId + "-" + upperId;
		}
	}
	private File file;
	private List<String> lines;
	private List<Range> rangeList;
	private Set<Long> validIdSet = new HashSet<>();

	@Override
	public void run() throws Exception {
		file = Util.loadFileFromResources("adventofcode2025/day05.txt");
		lines = Files.readAllLines(file.toPath());
		rangeList = new ArrayList<>();
		for(String line : lines){
			if(line.isEmpty()){
				break;
			}
			List<String> split = Arrays.asList(line.split("-"));
			Long lowerId = Long.parseLong(split.get(0));
			Long upperId = Long.parseLong(split.get(1));
			rangeList.add(new Range(lowerId, upperId));
		}
		List<Range> sortedAndMergedRangeList = sortAndMergeRangeList(rangeList);
		long total = countFreshIds(sortedAndMergedRangeList);
		System.out.println(total);
	}
	private List<Range> sortAndMergeRangeList(List<Range> rangeList){
		List<Range> sortedAndMergedRangeList = new ArrayList<>();
		if(!rangeList.isEmpty()){
			rangeList.sort(Comparator.comparingLong(r -> r.lowerId));
			Range current = rangeList.getFirst();
			for(int i = 1; i < rangeList.size(); i++){
				Range next = rangeList.get(i);
				if(next.lowerId <= current.upperId + 1){
					current.upperId = Math.max(current.upperId, next.upperId);
				}
				else{
					sortedAndMergedRangeList.add(current);
					current = next;
				}
			}
			sortedAndMergedRangeList.add(current);
		}
		return sortedAndMergedRangeList;
	}
	private long countFreshIds(List<Range> sortedAndMergedRangeList){
		long total = 0;
		for(Range range : sortedAndMergedRangeList){
			total += (range.upperId - range.lowerId + 1);
		}
		return total;
	}
}
