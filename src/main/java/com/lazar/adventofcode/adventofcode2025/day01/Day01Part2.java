package com.lazar.adventofcode.adventofcode2025.day01;

import com.lazar.adventofcode.core.App;
import com.lazar.adventofcode.util.Util;

import java.io.File;
import java.nio.file.Files;
import java.util.List;

public class Day01Part2 implements App {
	private File file;
	private int startNum = 50;
	private int size = 100;
	private int numberOfZeroes = 0;
	private int currentNum = 0;

	@Override
	public void run() throws Exception {
		file = Util.loadFileFromResources("adventofcode2025/day01.txt");
		List<String> lines = Files.readAllLines(file.toPath());
		currentNum = startNum;
		for (String line : lines) {
			numberOfZeroes += countZeroesDuringRotation(currentNum, line);
			currentNum = rotate(currentNum, line);
		}
		System.out.println("Number of zeroes: " + numberOfZeroes);
	}

	private int countZeroesDuringRotation(int num, String rotation) throws IllegalArgumentException {
		String rotationDirection = String.valueOf(rotation.charAt(0));
		int rotationAmount = Integer.parseInt(rotation.substring(1));
		int zeroes = 0;

		int firstClick;

		if (rotationDirection.equals("R")) {
			firstClick = (size - (num % size)) % size;
			if (firstClick == 0) {
				firstClick = size;
			}
		}
		else if (rotationDirection.equals("L")) {
			firstClick = (num % size);
			if (firstClick == 0) {
				firstClick = size;
			}
		}
		else {
			throw new IllegalArgumentException("Invalid rotation.");
		}

		if (firstClick <= rotationAmount) {
			zeroes = 1 + (rotationAmount - firstClick) / size;
		}
		else {
			zeroes = 0;
		}

		return zeroes;
	}

	private int rotate(Integer num, String rotation) throws IllegalArgumentException {
		String rotationDirection = String.valueOf(rotation.charAt(0));
		int rotationAmount = Integer.parseInt(rotation.substring(1));
		int newNum;
		int wrappedNum;
		if (rotationDirection.equals("L")) {
			newNum = num - rotationAmount;
		}
		else if (rotationDirection.equals("R")) {
			newNum = num + rotationAmount;
		}
		else {
			throw new IllegalArgumentException("Invalid rotation.");
		}
		wrappedNum = (newNum % size + size) % size;
		return wrappedNum;
	}
}
