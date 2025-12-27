package com.lazar.adventofcode.util;

import java.util.concurrent.TimeUnit;

public class Timer {
	private long startTime;
	private long endTime;
	private boolean running = false;

	public Timer start() {
		startTime = System.nanoTime();
		running = true;
		return this;
	}

	public Timer stop() {
		endTime = System.nanoTime();
		running = false;
		return this;
	}

	public double getElapsedMillis() {
		long end;
		if (running) {
			end = System.nanoTime();
		}
		else {
			end = endTime;
		}
		return (end - startTime) / 1_000_000.0;
	}

	public long getElapsedNanos() {
		long end;
		if (running) {
			end = System.nanoTime();
		}
		else {
			end = endTime;
		}
		return end - startTime;
	}

	@Override
	public String toString() {
		return String.format("%.3f ms", getElapsedMillis());
	}
	public String elapsedTimeString() {
		return "Elapsed: " + this;
	}
}
