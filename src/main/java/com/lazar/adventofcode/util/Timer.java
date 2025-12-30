package com.lazar.adventofcode.util;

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

	private long elapsedNanos() {
		long end;
		if (running) {
			end = System.nanoTime();
		}
		else {
			end = endTime;
		}
		return end - startTime;
	}

	public double getElapsedSeconds() {
		return elapsedNanos() / 1_000_000_000.0;
	}

	public double getElapsedMilliseconds() {
		return elapsedNanos() / 1_000_000.0;
	}

	public long getElapsedNanos() {
		return elapsedNanos();
	}

	@Override
	public String toString() {
		return String.format("Elapsed: %.6f s", getElapsedSeconds());
	}
}
