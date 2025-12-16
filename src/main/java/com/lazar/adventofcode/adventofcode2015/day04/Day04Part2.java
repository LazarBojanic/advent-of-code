package com.lazar.adventofcode.adventofcode2015.day04;

import com.lazar.adventofcode.core.App;
import com.lazar.adventofcode.util.Util;

import java.io.File;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;

public class Day04Part2 implements App {
	private File file;
	private String secret;
	@Override
	public void run() throws Exception {
		file = Util.loadFileFromResources("adventofcode2015/day04.txt");
		secret = Files.readString(file.toPath());
		System.out.println(findNumberForHash(secret));
	}

	public long findNumberForHash(String secret) throws NoSuchAlgorithmException {
		String hash;
		boolean found = false;
		long number = 0;
		while(!found && number < 10000000000000L){
			hash = getMD5Hash(secret.concat(String.valueOf(number)));
			if(hash.startsWith("000000")){
				System.out.println(hash);
				found = true;
			}
			else{
				number++;
			}
		}
		return number;
	}

	public String getMD5Hash(String data) throws NoSuchAlgorithmException {
		String result;
		MessageDigest digest = MessageDigest.getInstance("MD5");
		byte[] hashBytes = digest.digest(data.getBytes(StandardCharsets.UTF_8));
		result = bytesToHex(hashBytes);
		return result;
	}

	private String bytesToHex(byte[] hash) {
		StringBuilder sb = new StringBuilder();
		for (byte b : hash) {
			sb.append(String.format("%02x", b));
		}
		return sb.toString();
	}


}
