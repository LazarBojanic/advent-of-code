package com.lazar.adventofcode.adventofcode2025.day05;

import com.lazar.adventofcode.core.App;
import com.lazar.adventofcode.util.Util;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.io.File;
import java.nio.file.Files;
import java.util.*;

public class Day05Part1 implements App {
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
	private List<Long> idList;
	private Set<Long> validIdSet = new HashSet<>();

	@Override
	public void run() throws Exception {
		file = Util.loadFileFromResources("adventofcode2025/day05.txt");
		lines = Files.readAllLines(file.toPath());
		boolean completedRangeList = false;
		rangeList = new ArrayList<>();
		idList = new ArrayList<>();
		for(String line : lines){
			if(line.isEmpty()){
				completedRangeList = true;
				continue;
			}
			if(!completedRangeList){
				List<String> split = Arrays.asList(line.split("-"));
				Long lowerId = Long.parseLong(split.get(0));
				Long upperId = Long.parseLong(split.get(1));
				rangeList.add(new Range(lowerId, upperId));
			}
			else{
				idList.add(Long.parseLong(line));
			}
		}
		validIdSet = getValidIdList(rangeList, idList);
		System.out.println(validIdSet.size());

	}
	public Set<Long> getValidIdList(List<Range> rangeList, List<Long> idList){
		rangeList.sort(Comparator.comparingLong(r -> r.lowerId));
		Set<Long> validIdList = new HashSet<>();
		for(Long id : idList){
			for(Range range : rangeList){
				if (id >= range.lowerId && id <= range.upperId) {
					validIdList.add(id);
					break;
				}
			}
		}
		return validIdList;
	}

}
