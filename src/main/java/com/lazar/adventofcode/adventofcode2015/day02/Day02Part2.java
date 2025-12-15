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

public class Day02Part2 implements App {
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
		private Integer maxSideArea;
		private Integer area;
		private Integer volume;
		private Integer maxLength;
		private Integer minLength;
		private Integer midLength;
		private Integer sumLengths;
		private Integer minCircumference;
		private Integer maxCircumference;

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
			this.maxSideArea = getMaxSideArea();
			this.area = getArea();
			this.volume = getVolume();
			this.sumLengths = getSumLengths();
			this.maxLength = getMaxLength();
			this.minLength = getMinLength();
			this.midLength = getMidLength();
			this.minCircumference = getMinCircumference();
			this.maxCircumference = getMaxCircumference();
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
		public int getMinSideArea() {
			if(this.minSideArea != null){
				return this.minSideArea;
			}
			return Math.min(Math.min(getSideXArea(), getSideYArea()), getSideZArea());
		}
		public int getMaxSideArea() {
			if(this.maxSideArea != null){
				return this.maxSideArea;
			}
			return Math.max(Math.max(getSideXArea(), getSideYArea()), getSideZArea());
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
		public int getSumLengths() {
			if(sumLengths != null){
				return sumLengths;
			}
			return x + y + z;
		}
		public int getMinLength() {
			if(minLength != null){
				return minLength;
			}
			return Math.min(Math.min(x, y), z);
		}
		public int getMaxLength() {
			if(maxLength != null){
				return maxLength;
			}
			return Math.max(Math.max(x, y), z);
		}
		public int getMidLength() {
			if(midLength != null){
				return midLength;
			}
			return getSumLengths() - getMinLength() - getMaxLength();
		}
		public int getMinCircumference() {
			if(minCircumference != null){
				return minCircumference;
			}
			return 2 * (getMinLength() + getMidLength());
		}
		public int getMaxCircumference() {
			if(maxCircumference != null){
				return maxCircumference;
			}
			return 2 * (getMidLength() + getMaxLength());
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
		System.out.println(calculateNeededRibbon(giftList));
	}
	private int calculateNeededRibbon(List<Box> giftList) {
		int needed = 0;
		for(Box box : giftList){
			needed += box.getMinCircumference() + box.getVolume();
		}
		return needed;
	}
}
