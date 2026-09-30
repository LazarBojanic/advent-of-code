package com.lazar.adventofcode.adventofcode2019.day04;
import com.lazar.adventofcode.core.App;
import com.lazar.adventofcode.util.Util;

import java.io.File;
import java.nio.file.Files;
import java.util.List;
public class Day04Part2 implements App {
	private File file;
	private List<String> lines;
	@Override
	public void run() throws Exception {
		file = Util.loadFileFromResources("adventofcode2019/day04.txt");
		lines = Files.readAllLines(file.toPath());
		String input = lines.getFirst();
		System.out.println(findNumberOfValidPasswords(input));
	}
	private long findNumberOfValidPasswords(String input) {
		long count = 0;
		String[] parts = input.split("-");
		String lowerString = parts[0];
		String upperString = parts[1];
		long lower = Long.parseLong(lowerString);
		long upper = Long.parseLong(upperString);
		for (long i = lower; i <= upper; i++) {
			String current = String.valueOf(i);
			int groupLength = 1;
			boolean digitsAlwaysIncreaseOrStayTheSame = true;
			boolean hasAPairOfExactlyTwoDigits = false;
			for (int j = 0; j < current.length() - 1; j++) {
				long first = current.charAt(j) - '0';
				long second = current.charAt(j + 1) - '0';
				if (first > second) {
					digitsAlwaysIncreaseOrStayTheSame = false;
					break;
				}
				if (first == second) {
					groupLength++;
				}
				else {
					if (groupLength == 2) {
						hasAPairOfExactlyTwoDigits = true;
					}
					groupLength = 1;
				}
			}
			if (groupLength == 2) {
				hasAPairOfExactlyTwoDigits = true;
			}
			if (digitsAlwaysIncreaseOrStayTheSame && hasAPairOfExactlyTwoDigits) {
				count++;
			}
		}
		return count;
	}
	private long OTHERS_SOLUTION_findNumberOfValidPasswords(String input) {
		String[] parts = input.split("-");
		long lower = Long.parseLong(parts[0]);
		long upper = Long.parseLong(parts[1]);
		return OTHER_SOLUTION_generatePasswords(
			0,
			0,
			0,
			1,
			false,
			lower,
			upper
		);
	}
	private long OTHER_SOLUTION_generatePasswords(
		int position,
		int previousDigit,
		long number,
		int groupLength,
		boolean hasExactPair,
		long lower,
		long upper
	) {
		if (position == 6) {
			boolean valid = number >= lower
				&& number <= upper
				&& (hasExactPair || groupLength == 2);
			if(valid){
				return 1;
			}
			else{
				return 0;
			}
		}
		long count = 0;
		for (int digit = previousDigit; digit <= 9; digit++) {
			int newGroupLength;
			boolean newHasExactPair = hasExactPair;
			if (digit == previousDigit) {
				newGroupLength = groupLength + 1;
			}
			else {
				newHasExactPair = hasExactPair || groupLength == 2;
				newGroupLength = 1;
			}
			count += OTHER_SOLUTION_generatePasswords(
				position + 1,
				digit,
				number * 10 + digit,
				newGroupLength,
				newHasExactPair,
				lower,
				upper
			);
		}
		return count;
	}
}
