package com.lazar.adventofcode.adventofcode2019.day02;

import com.lazar.adventofcode.core.App;
import com.lazar.adventofcode.util.Util;

import java.io.File;
import java.nio.file.Files;
import java.util.Arrays;
import java.util.List;

public class Day02Part1 implements App {
	private File file;
	private String input;
	private int[] nums;

	@Override
	public void run() throws Exception {
		file = Util.loadFileFromResources("adventofcode2019/day02.txt");
		input = Files.readString(file.toPath());
		nums = Arrays.stream(input.split(","))
			.mapToInt(Integer::parseInt)
			.toArray();
		System.out.println(processProgram(nums));
	}

	private int processProgram(int[] nums) {
		nums[1] = 12;
		nums[2] = 2;
		int opCode;
		int firstOperandIndex;
		int secondOperandIndex;
		int thirdOperandIndex;
		int currentRes;
		for (int i = 0; i < nums.length - 3; i += 4) {
			opCode = nums[i];
			if (opCode == 99) {
				break;
			}
			firstOperandIndex = nums[i + 1];
			secondOperandIndex = nums[i + 2];
			thirdOperandIndex = nums[i + 3];
			if (opCode == 1) {
				currentRes = nums[firstOperandIndex] + nums[secondOperandIndex];
			}
			else if (opCode == 2) {
				currentRes = nums[firstOperandIndex] * nums[secondOperandIndex];
			}
			else {
				System.out.println("Something went wrong");
				break;
			}
			nums[thirdOperandIndex] = currentRes;
		}
		return nums[0];
	}
}
