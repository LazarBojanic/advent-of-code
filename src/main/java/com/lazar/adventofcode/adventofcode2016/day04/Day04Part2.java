package com.lazar.adventofcode.adventofcode2016.day04;

import com.lazar.adventofcode.core.App;
import com.lazar.adventofcode.util.Util;

import java.io.File;
import java.nio.file.Files;
import java.util.*;
public class Day04Part2 implements App {
	private File file;
	private List<String> lines;
	@Override
	public void run() throws Exception {
		file = Util.loadFileFromResources("adventofcode2016/day04.txt");
		lines = Files.readAllLines(file.toPath());
		System.out.println(findNorthPoleRoomId(lines));
	}
	private int findNorthPoleRoomId(List<String> lines) {
		for(String line : lines){
			int lastIndexOfDash = line.lastIndexOf("-");
			String first = line.substring(0, lastIndexOfDash);
			String second = line.substring(lastIndexOfDash + 1);
			int code = Integer.parseInt(
				second.substring(0, second.indexOf('['))
			);
			int shifts = code % 26;
			StringBuilder resStringBuilder = new StringBuilder();
			for(char c : first.toCharArray()){
				if(c == '-'){
					resStringBuilder.append(" ");
				}
				else{
					int shifted = c - 'a' + shifts;
					if(shifted > 25){
						shifted = shifted - 26;
					}
					char shiftedChar = (char) (shifted + 'a');
					resStringBuilder.append(shiftedChar);
				}
			}
			String res = resStringBuilder.toString();
			if(res.contains("northpole")){
				return code;
			}
		}
		return -1;
	}
}
