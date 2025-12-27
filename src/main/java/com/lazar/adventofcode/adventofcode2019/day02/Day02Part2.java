package com.lazar.adventofcode.adventofcode2019.day02;

import com.lazar.adventofcode.core.App;
import com.lazar.adventofcode.util.Util;

import java.io.File;
import java.nio.file.Files;
import java.util.Arrays;
import java.util.List;

public class Day02Part2 implements App {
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
		System.out.println(findNounAndVerb(nums));
	}

	private int findNounAndVerb(int[] nums) {
		int target = 19690720;
		int[] original = Arrays.copyOf(nums, nums.length);
		int[] working = new int[nums.length];
		for (int noun = 0; noun <= 100; noun++) {
			for (int verb = 0; verb <= 100; verb++) {
				System.arraycopy(original, 0, working, 0, original.length);
				if (processProgram(working, noun, verb) == target) {
					return noun * 100 + verb;
				}
			}
		}
		return -1;
	}

	private int processProgram(int[] nums, int noun, int verb) {
		nums[1] = noun;
		nums[2] = verb;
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
