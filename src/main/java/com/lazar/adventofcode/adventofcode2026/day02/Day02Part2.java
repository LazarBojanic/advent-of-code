package com.lazar.adventofcode.adventofcode2026.day02;

import com.lazar.adventofcode.core.App;
import com.lazar.adventofcode.util.Util;

import java.io.File;
import java.nio.file.Files;
import java.util.List;

public class Day02Part2 implements App {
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
		public Waypoint travelDistance(int distance){
			return new Waypoint((this.value + distance) % LENGTH);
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
		int[] waypoints = new int[LENGTH];
		for(int i = 0; i < input.length(); i++){
			char c = input.charAt(i);
			int value = new Waypoint(c).value;
			waypoints[value]++;
		}
		int waypointCount = 0;
		for(int i = 0; i < LENGTH; i++){
			if(waypoints[i] != 0){
				waypointCount++;
			}
		}

		Waypoint currentWaypoint = new Waypoint(0);
		for(int i = 0; i < waypointCount; i++){
			int maxDistance = 0;
			int maxWaypoint = 0;
			for(int j = 0; j < LENGTH; j++){
				if(waypoints[j] != 0){
					Waypoint newWaypoint = new Waypoint(j);
					int distance = currentWaypoint.distanceToNewWaypoint(newWaypoint);
					if(distance > maxDistance){
						maxDistance = distance;
						maxWaypoint = j;
					}
				}
			}
			Waypoint newWaypoint = new Waypoint(maxWaypoint);
			int distance = currentWaypoint.distanceToNewWaypoint(newWaypoint);
			res += distance + (waypoints[maxWaypoint] - 1) * 6;
			currentWaypoint = newWaypoint;
			waypoints[maxWaypoint] = 0;
		}
		return res;
	}

}
