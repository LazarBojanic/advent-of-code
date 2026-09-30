package com.lazar.adventofcode.adventofcode2019.day04;
import com.lazar.adventofcode.core.App;
import com.lazar.adventofcode.util.Timer;
import com.lazar.adventofcode.util.Util;

import java.io.File;
import java.nio.file.Files;
import java.util.List;
public class Day04Part1 implements App {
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
			boolean hasAtLeastOnePairOfAdjacentDigits = false;
			boolean digitsAlwaysIncreaseOrStayTheSame = true;
			for (int j = 0; j < current.length() - 1; j++) {
				long first = current.charAt(j) - '0';
				long second = current.charAt(j + 1) - '0';
				if (first > second) {
					digitsAlwaysIncreaseOrStayTheSame = false;
					break;
				}
				if (first == second) {
					hasAtLeastOnePairOfAdjacentDigits = true;
				}
			}
			if (digitsAlwaysIncreaseOrStayTheSame && hasAtLeastOnePairOfAdjacentDigits) {
				count++;
			}
		}
		return count;
	}
	private long OTHERS_SOLUTION_findNumberOfValidPasswords(String input) {
		String[] parts = input.split("-");
		long lower = Long.parseLong(parts[0]);
		long upper = Long.parseLong(parts[1]);
		return OTHER_SOLUTION_generatePasswords(0, 0, 0, false, lower, upper);
	}
	private long OTHER_SOLUTION_generatePasswords(
		int position,
		int previousDigit,
		long number,
		boolean hasPair,
		long lower,
		long upper
	) {
		if (position == 6) {
			if (number >= lower && number <= upper && hasPair) {
				return 1;
			}
			else {
				return 0;
			}
		}
		long count = 0;
		for (int digit = previousDigit; digit <= 9; digit++) {
			count += OTHER_SOLUTION_generatePasswords(
				position + 1,
				digit,
				number * 10 + digit,
				hasPair || digit == previousDigit,
				lower,
				upper
			);
		}
		return count;
	}
}
