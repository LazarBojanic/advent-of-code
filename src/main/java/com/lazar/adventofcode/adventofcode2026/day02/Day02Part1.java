package com.lazar.adventofcode.adventofcode2026.day02;

import com.lazar.adventofcode.core.App;
import com.lazar.adventofcode.util.Util;

import java.io.File;
import java.nio.file.Files;
import java.util.List;

public class Day02Part1 implements App {
	private File file;
	private String input;
	
	static int RED = 0;
	static int ORANGE = 1;
	static int YELLOW = 2;
	static int GREEN = 3;
	static int BLUE = 4;
	static int VIOLET = 5;
	static int LENGTH = 6;

	public static class Waypoint{
		public int value;
		public Waypoint(int value){
			this.value = value;
		}
		public Waypoint(char color){
			switch(color){
				case 'r':
					this.value = RED;
					break;
				case 'o':
					this.value = ORANGE;
					break;
				case 'y':
					this.value = YELLOW;
					break;
				case 'g':
					this.value = GREEN;
					break;
				case 'b':
					this.value = BLUE;
					break;
				case 'v':
					this.value = VIOLET;
					break;
			}
		}
		public int distanceToNewWaypoint(Waypoint newWaypoint){
			if(newWaypoint.value > this.value){
				return newWaypoint.value - this.value;
			}
			else{
				return LENGTH - this.value % LENGTH + newWaypoint.value;
			}
		}
	}
	
	@Override
	public void run() throws Exception {
		file = Util.loadFileFromResources("adventofcode2026/day02.txt");
		input = Files.readString(file.toPath());
		int res = getDistance(input);
		System.out.println(res);
	}
	private int getDistance(String input){
		int res = 0;
		Waypoint currentWaypoint = new Waypoint('r');
		for(int i = 0; i < input.length(); i++){
			char c = input.charAt(i);
			Waypoint newWaypoint = new Waypoint(c);
			int distance = currentWaypoint.distanceToNewWaypoint(newWaypoint);
			res += distance;
			currentWaypoint = newWaypoint;
		}
		return res;
	}

}
