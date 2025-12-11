package com.lazar.adventofcode.util;

import java.io.File;
import java.io.FileNotFoundException;

public class Util {
	public static File loadFileFromResources(String fileName) throws FileNotFoundException {
		ClassLoader classLoader = Util.class.getClassLoader();
		var url = classLoader.getResource(fileName);
		if (url != null) {
			return new File(url.getFile());
		}
		throw new FileNotFoundException("File not found: " + fileName);
	}
}
