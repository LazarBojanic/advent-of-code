package com.lazar.adventofcode.adventofcode2015.day02;

import com.lazar.adventofcode.core.App;
import com.lazar.adventofcode.util.Util;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.File;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.List;

public class Day02Part1 implements App {
	@NoArgsConstructor
	public class Box {
		@Getter
		@Setter
		private Integer x;
		@Getter
		@Setter
		private Integer y;
		@Getter
		@Setter
		private Integer z;
		private Integer sideXArea;
		private Integer sideYArea;
		private Integer sideZArea;
		private Integer minSideArea;
		private Integer area;
		private Integer volume;

		public Box(Integer x, Integer y, Integer z) {
			this.x = x;
			this.y = y;
			this.z = z;
			calculate();
		}
		public void calculate() {
			this.sideXArea = getSideXArea();
			this.sideYArea = getSideYArea();
			this.sideZArea = getSideZArea();
			this.minSideArea = getMinSideArea();
			this.area = getArea();
			this.volume = getVolume();
		}


		public int getSideXArea() {
			if(this.sideXArea != null){
				return this.sideXArea;
			}
			return x * y;
		}
		public int getSideYArea() {
			if(this.sideYArea != null){
				return this.sideYArea;
			}
			return y * z;
		}
		public int getSideZArea() {
			if(this.sideZArea != null){
				return this.sideZArea;
			}
			return z * x;
		}
		public int getArea() {
			if(this.area != null){
				return this.area;
			}
			return 2 * (getSideXArea() + getSideYArea() + getSideZArea());
		}
		public int getVolume() {
			if(this.volume != null){
				return this.volume;
			}
			return x * y * z;
		}
		public int getMinSideArea() {
			if(this.minSideArea != null){
				return this.minSideArea;
			}
			return Math.min(Math.min(getSideXArea(), getSideYArea()), getSideZArea());
		}
	}
	private File file;
	private List<String> lines;
	private List<Box> giftList;


	@Override
	public void run() throws Exception {
		file = Util.loadFileFromResources("adventofcode2015/day02.txt");
		lines = Files.readAllLines(file.toPath());
		giftList = new ArrayList<>();
		for(String line : lines){
			String[] parts = line.split("x");
			int x = Integer.parseInt(parts[0]);
			int y = Integer.parseInt(parts[1]);
			int z = Integer.parseInt(parts[2]);
			giftList.add(new Box(x, y, z));
		}
		System.out.println(calculateNeededPaper(giftList));
	}
	private int calculateNeededPaper(List<Box> giftList){
		int needed = 0;
		for(Box box : giftList){
			needed += box.getArea() + box.getMinSideArea();
		}
		return needed;
	}
}
