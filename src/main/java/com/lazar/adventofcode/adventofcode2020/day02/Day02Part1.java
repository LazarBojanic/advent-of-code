package com.lazar.adventofcode.adventofcode2020.day02;

import com.lazar.adventofcode.core.App;
import com.lazar.adventofcode.util.Util;

import java.io.File;
import java.nio.file.Files;
import java.util.List;

public class Day02Part1 implements App {
	private File file;
	private List<String> lines;
	@Override
	public void run() throws Exception {
		file = Util.loadFileFromResources("adventofcode2020/day02.txt");
		lines = Files.readAllLines(file.toPath());
		System.out.println(getValidPasswords(lines));
	}
	private int getValidPasswords(List<String> lines){
		int result = 0;
		for (String line : lines) {
			if (isValidPassword(line)) {
				result++;
			}
		}
		return result;
	}
	private boolean isValidPassword(String line){
		String[] parts = line.split(": ");
		String policy = parts[0];
		String password = parts[1];
		String[] policyParts = policy.split(" ");
		String policyCharacterOccurrences = policyParts[0];
		char policyCharacter = policyParts[1].charAt(0);
		String[] policyCharacterOccurrencesParts = policyCharacterOccurrences.split("-");
		int minOccurrence = Integer.parseInt(policyCharacterOccurrencesParts[0]);
		int maxOccurrence = Integer.parseInt(policyCharacterOccurrencesParts[1]);
		int characterOccurrences = 0;
		for(int i = 0; i < password.length(); i++){
			if(password.charAt(i) == policyCharacter){
				characterOccurrences++;
			}
		}
		return minOccurrence <= characterOccurrences && characterOccurrences <= maxOccurrence;
	}
}
