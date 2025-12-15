package com.lazar.adventofcode.adventofcode2025.day02;

import com.lazar.adventofcode.core.App;
import com.lazar.adventofcode.util.Util;

import java.io.File;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;



public class Day02Part2 implements App {

	private File file;
	private String text;
	private List<String> list;
	private List<Long> invalidIdList;
	private long sum;
	@Override
	public void run() throws Exception {
		file = Util.loadFileFromResources("adventofcode2025/day02.txt");
		text = Files.readString(file.toPath());
		list = Arrays.asList(text.split(","));
		invalidIdList = new ArrayList<>();
		sum = 0;
		for(String idRange: list){
			String[] range = idRange.split("-");
			long lowerId = Long.parseLong(range[0]);
			long upperId = Long.parseLong(range[1]);
			invalidIdList.addAll(findRepeated(lowerId, upperId));
		}
		for(Long id: invalidIdList){
			sum += id;
		}
		System.out.println("Sum: " + sum);
	}

	public List<Long> findRepeated(long lower, long upper) {
		List<Long> result = new ArrayList<>();
		String nString;
		int nStringLength;
		for (long n = lower; n <= upper; n++) {
			nString = Long.toString(n);
			nStringLength = nString.length();
			for(int k = 2; k <= nStringLength; k++){
				if (isRepeatedKTimes(n, k)) {
					if(!result.contains(n)){
						result.add(n);
					}
				}
			}
		}

		return result;
	}

	private boolean isRepeatedKTimes(long n, long k) {

		String s = String.valueOf(n);
		long len = s.length();

		if (len % k != 0) {
			return false;
		}

		long subLen = len / k;

		String part = s.substring(0, (int) subLen);

		StringBuilder sb = new StringBuilder();
		for (long i = 0; i < k; i++) {
			sb.append(part);
		}

		return sb.toString().equals(s);
	}
}
