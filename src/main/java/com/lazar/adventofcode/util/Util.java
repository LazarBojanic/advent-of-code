package com.lazar.adventofcode.util;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.List;

public class Util {
	public static File loadFileFromResources(String fileName) throws FileNotFoundException {
		ClassLoader classLoader = Util.class.getClassLoader();
		var url = classLoader.getResource(fileName);
		if (url != null) {
			return new File(url.getFile());
		}
		throw new FileNotFoundException("File not found: " + fileName);
	}
	public static void printMatrix(String[][] array) {
		for (String[] strings : array) {
			for (String string : strings) {
				System.out.print(string);
				System.out.print(" ");
			}
			System.out.println();
		}
	}
	public static <T> void printList(List<T> list){
		for (T element : list){
			System.out.println(element);
		}
	}
}
