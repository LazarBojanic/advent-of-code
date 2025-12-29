package com.lazar.adventofcode.adventofcode2020.day04;

import com.lazar.adventofcode.core.App;
import com.lazar.adventofcode.util.Timer;
import com.lazar.adventofcode.util.Util;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.File;
import java.lang.reflect.Field;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.HexFormat;
import java.util.List;

public class Day04Part2 implements App {
	@Data
	@NoArgsConstructor
	@AllArgsConstructor
	public static class Passport {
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
		Timer timer = new Timer();
		timer.start();
		System.out.println(getValidPassports(lines));
		timer.stop();
		System.out.println(timer.elapsedTimeString());
	}

	private List<Passport> loadPassports(List<String> lines) throws NoSuchFieldException, IllegalAccessException {
		List<Passport> passports = new ArrayList<>();
		Passport passport = new Passport();
		for (String line : lines) {
			if (!line.isEmpty()) {
				String[] parts = line.split(" ");
				for (String part : parts) {
					String[] keyValuePair = part.split(":");
					String field = keyValuePair[0];
					String value = keyValuePair[1];
					Field[] passportFields = passport.getClass().getDeclaredFields();
					for (Field passportField : passportFields) {
						if (passportField.getName().equals(field)) {
							passport.getClass().getField(field).set(passport, value);
						}
					}
				}
			}
			else {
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
		for (Passport passport : passports) {
			Field[] declaredFields = passport.getClass().getDeclaredFields();
			boolean validByr = false;
			boolean validIyr = false;
			boolean validEyr = false;
			boolean validHgt = false;
			boolean validHcl = false;
			boolean validEcl = false;
			boolean validPid = false;
			for (Field passportField : declaredFields) {
				Object valueObj = passportField.get(passport);
				if (!passportField.getName().equals("cid") && valueObj != null) {
					String value = valueObj.toString();
					if(!value.isEmpty()){
						switch (passportField.getName()) {
							case "byr" -> {
								try{
									long byrLong = Long.parseLong(value);
									validByr = value.length() == 4 && byrLong >= 1920 && byrLong <= 2002;
								}
								catch (NumberFormatException e){
									validByr = false;
								}
							}
							case "iyr" -> {
								try{
									long iyrLong = Long.parseLong(value);
									validIyr = value.length() == 4 && iyrLong >= 2010 && iyrLong <= 2020;
								}
								catch (NumberFormatException e){
									validIyr = false;
								}

							}
							case "eyr" -> {
								try{
									long eyrLong = Long.parseLong(value);
									validEyr = value.length() == 4 && eyrLong >= 2020 && eyrLong <= 2030;
								}
								catch (NumberFormatException e){
									validEyr = false;
								}

							}
							case "hgt" -> {
								try{
									if(value.endsWith("cm") || value.endsWith("in")) {
										long hgtLong = Long.parseLong(value.substring(0, value.length() - 2));
										if (value.endsWith("cm")) {
											validHgt = hgtLong >= 150 && hgtLong <= 193;
										}
										else if (value.endsWith("in")) {
											validHgt = hgtLong >= 59 && hgtLong <= 76;
										}
									}
									else{
										validHgt = false;
									}
								}
								catch(NumberFormatException e){
									validHgt = false;
								}
							}
							case "hcl" -> {
								if(value.startsWith("#") && value.length() == 7){
									for (int i = 1; i < value.length(); i++) {
										char c = value.charAt(i);
										if(!HexFormat.isHexDigit(c)){
											validHcl = false;
											break;
										}
									}
									validHcl = true;
								}
								else{
									validHcl = false;
								}
							}
							case "ecl" -> {
								validEcl = value.equals("amb") || value.equals("blu") || value.equals("brn") || value.equals("gry") || value.equals("grn") || value.equals("hzl") || value.equals("oth");
							}
							case "pid" -> {
								if(value.length() == 9){
									for(int i = 0; i < value.length(); i++){
										char c = value.charAt(i);
										if(!Character.isDigit(c)){
											validPid = false;
											break;
										}
									}
									validPid = true;
								}
								else{
									validPid = false;
								}
							}
						}
					}
				}
			}
			if (validByr && validIyr && validEyr && validHgt && validHcl && validEcl && validPid) {
				validPassports++;
			}
		}
		return validPassports;
	}
}
