package com.lazar.adventofcode.adventofcode2020.day04;

import com.lazar.adventofcode.core.App;
import com.lazar.adventofcode.util.Util;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.File;
import java.lang.reflect.Field;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.List;

public class Day04Part1 implements App {
	@Data
	@NoArgsConstructor
	@AllArgsConstructor
	public static class Passport{
		public String byr;
		public String iyr;
		public String eyr;
		public String hgt;
		public String hcl;
		public String ecl;
		public String pid;
		public String cid;
	}
	private File file;
	private List<String> lines;
	@Override
	public void run() throws Exception {
		file = Util.loadFileFromResources("adventofcode2020/day04.txt");
		lines = Files.readAllLines(file.toPath());
		System.out.println(getValidPassports(lines));
	}
	private List<Passport> loadPassports(List<String> lines) throws NoSuchFieldException, IllegalAccessException {
		List<Passport> passports = new ArrayList<>();
		Passport passport = new Passport();
		for (String line : lines) {
			if(!line.isEmpty()) {
				String[] parts = line.split(" ");
				for(String part : parts) {
					String[] keyValuePair = part.split(":");
					String field = keyValuePair[0];
					String value = keyValuePair[1];
					Field[] passportFields = passport.getClass().getDeclaredFields();
					for(Field passportField : passportFields) {
						if(passportField.getName().equals(field)) {
							passport.getClass().getField(field).set(passport, value);
						}
					}
				}
			}
			else{
				passports.add(passport);
				passport = new Passport();
			}
		}
		passports.add(passport);
		return passports;
	}
	private int getValidPassports(List<String> lines) throws NoSuchFieldException, IllegalAccessException {
		List<Passport> passports = loadPassports(lines);
		int validPassports = 0;
		for(Passport passport : passports) {
			Field[] declaredFields = passport.getClass().getDeclaredFields();
			int presentFields = 0;
			for(Field passportField : declaredFields) {
				if(!passportField.getName().equals("cid") && passportField.get(passport) != null) {
					presentFields++;
				}
			}
			if(presentFields == declaredFields.length - 1) {
				validPassports++;
			}
		}
		return validPassports;
	}
}
