package com.lazar.adventofcode;

import com.lazar.adventofcode.core.App;
import org.jline.reader.LineReader;
import org.jline.reader.LineReaderBuilder;
import org.jline.reader.UserInterruptException;
import org.jline.terminal.Terminal;
import org.jline.terminal.TerminalBuilder;

import java.util.Random;
import java.util.concurrent.atomic.AtomicBoolean;

public class Main {

	private static final String RESET = "\u001B[0m";
	private static final String RED = "\u001B[31m";
	private static final String GREEN = "\u001B[32m";
	private static final String YELLOW = "\u001B[33m";
	private static final String BLUE = "\u001B[34m";
	private static final String MAGENTA = "\u001B[35m";
	private static final String CYAN = "\u001B[36m";
	private static final String WHITE = "\u001B[37m";

	private static final String[] ORNAMENT_COLORS = {
		RED, YELLOW, BLUE, MAGENTA, CYAN, WHITE
	};

	private static final String AOC_LOGO = """
		[0;38;2;170;170;170m [0;38;2;85;255;85m▄▄▄[0;38;2;170;170;170m     [0;38;2;85;255;85m▄▄[0;38;2;170;170;170m                   [0;38;2;85;255;85m▄▄[0;38;2;170;170;170m              [0;38;2;85;255;85m▄▄▄[0;38;2;170;170;170m      [0;38;2;85;255;85m▄▄▄▄[0;38;2;170;170;170m          [0;38;2;85;255;85m▄▄[0;38;2;170;170;170m       [0m
		[0;38;2;85;255;85m██▀██[0;38;2;170;170;170m    [0;38;2;85;255;85m██[0;38;2;170;170;170m                   [0;38;2;85;255;85m██[0;38;2;170;170;170m             [0;38;2;85;255;85m██[0;38;2;170;170;170m [0;38;2;85;255;85m██[0;38;2;170;170;170m     [0;38;2;85;255;85;48;2;0;170;0m██[0;38;2;85;255;85m▀█[0;38;2;170;170;170m          [0;38;2;85;255;85m██[0;38;2;170;170;170m       [0m
		[0;38;2;85;255;85;48;2;0;170;0m▓▓[0;38;2;170;170;170m [0;38;2;85;255;85;48;2;0;170;0m▓▓[0;38;2;170;170;170m    [0;38;2;85;255;85;48;2;0;170;0m▓▓[0;38;2;170;170;170m                   [0;38;2;85;255;85;48;2;0;170;0m▓▓[0;38;2;170;170;170m             [0;38;2;85;255;85;48;2;0;170;0m▓▓[0;38;2;170;170;170m [0;38;2;85;255;85;48;2;0;170;0m▓▓[0;38;2;170;170;170m     [0;38;2;85;255;85;48;2;0;170;0m▓▓[0;38;2;170;170;170m            [0;38;2;85;255;85;48;2;0;170;0m▓▓[0;38;2;170;170;170m       [0m
		[0;38;2;85;255;85;48;2;0;170;0m▓▓[0;38;2;170;170;170m [0;38;2;85;255;85;48;2;0;170;0m▓▓[0;38;2;170;170;170m    [0;38;2;85;255;85;48;2;0;170;0m▓▓[0;38;2;170;170;170m                   [0;38;2;85;255;85;48;2;0;170;0m▓▓[0;38;2;170;170;170m             [0;38;2;85;255;85;48;2;0;170;0m▓▓[0;38;2;170;170;170m        [0;38;2;85;255;85;48;2;0;170;0m▓▓[0;38;2;170;170;170m            [0;38;2;85;255;85;48;2;0;170;0m▓▓[0;38;2;170;170;170m       [0m
		[0;38;2;85;255;85;48;2;0;170;0m▒▒[0;38;2;170;170;170m [0;38;2;85;255;85;48;2;0;170;0m▒▒[0;38;2;170;170;170m  [0;38;2;85;255;85m▄▄[0;38;2;85;255;85;48;2;0;170;0m▒▒[0;38;2;170;170;170m [0;38;2;85;255;85m▄▄[0;38;2;170;170;170m [0;38;2;85;255;85m▄▄[0;38;2;170;170;170m  [0;38;2;85;255;85m▄▄▄▄[0;38;2;170;170;170m [0;38;2;85;255;85m▄▄▄▄[0;38;2;170;170;170m  [0;38;2;85;255;85;48;2;0;170;0m▒▒▒▒[0;38;2;170;170;170m      [0;38;2;85;255;85m▄▄▄[0;38;2;170;170;170m  [0;38;2;85;255;85;48;2;0;170;0m▒▒[0;38;2;85;255;85m▄▄[0;38;2;170;170;170m      [0;38;2;85;255;85;48;2;0;170;0m▒▒[0;38;2;170;170;170m    [0;38;2;85;255;85m▄▄▄[0;38;2;170;170;170m   [0;38;2;85;255;85m▄▄[0;38;2;85;255;85;48;2;0;170;0m▒▒[0;38;2;170;170;170m  [0;38;2;85;255;85m▄▄▄▄[0;38;2;170;170;170m [0m
		[0;38;2;85;255;85;48;2;0;170;0m▒▒▒▒▒[0;38;2;170;170;170m [0;38;2;85;255;85;48;2;0;170;0m▒▒[0;38;2;170;170;170m [0;38;2;85;255;85;48;2;0;170;0m▒▒[0;38;2;170;170;170m [0;38;2;85;255;85;48;2;0;170;0m▒▒[0;38;2;170;170;170m [0;38;2;85;255;85;48;2;0;170;0m▒▒[0;38;2;170;170;170m [0;38;2;85;255;85;48;2;0;170;0m▒▒[0;38;2;170;170;170m [0;38;2;85;255;85;48;2;0;170;0m▒▒[0;38;2;170;170;170m [0;38;2;85;255;85;48;2;0;170;0m▒▒[0;38;2;170;170;170m [0;38;2;85;255;85;48;2;0;170;0m▒▒[0;38;2;170;170;170m [0;38;2;85;255;85;48;2;0;170;0m▒▒[0;38;2;170;170;170m       [0;38;2;85;255;85;48;2;0;170;0m▒▒[0;38;2;170;170;170m [0;38;2;85;255;85;48;2;0;170;0m▒▒[0;38;2;170;170;170m [0;38;2;85;255;85;48;2;0;170;0m▒▒[0;38;2;170;170;170m        [0;38;2;85;255;85;48;2;0;170;0m▒▒[0;38;2;170;170;170m   [0;38;2;85;255;85;48;2;0;170;0m▒▒[0;38;2;170;170;170m [0;38;2;85;255;85;48;2;0;170;0m▒▒[0;38;2;170;170;170m [0;38;2;85;255;85;48;2;0;170;0m▒▒[0;38;2;170;170;170m [0;38;2;85;255;85;48;2;0;170;0m▒▒[0;38;2;170;170;170m [0;38;2;85;255;85;48;2;0;170;0m▒▒[0;38;2;170;170;170m [0;38;2;85;255;85;48;2;0;170;0m▒▒[0;38;2;170;170;170m [0m
		[0;38;2;85;255;85;48;2;0;170;0m░░[0;38;2;170;170;170m [0;38;2;85;255;85;48;2;0;170;0m░░[0;38;2;170;170;170m [0;38;2;85;255;85;48;2;0;170;0m░░[0;38;2;170;170;170m [0;38;2;85;255;85;48;2;0;170;0m░░[0;38;2;170;170;170m [0;38;2;85;255;85;48;2;0;170;0m░░[0;38;2;170;170;170m [0;38;2;85;255;85;48;2;0;170;0m░░[0;38;2;170;170;170m [0;38;2;85;255;85;48;2;0;170;0m░░[0;38;2;0;170;0m▄[0;38;2;85;255;85;48;2;0;170;0m░░[0;38;2;170;170;170m [0;38;2;85;255;85;48;2;0;170;0m░░[0;38;2;170;170;170m [0;38;2;85;255;85;48;2;0;170;0m░░[0;38;2;170;170;170m [0;38;2;85;255;85;48;2;0;170;0m░░[0;38;2;170;170;170m       [0;38;2;85;255;85;48;2;0;170;0m░░[0;38;2;170;170;170m [0;38;2;85;255;85;48;2;0;170;0m░░[0;38;2;170;170;170m [0;38;2;85;255;85;48;2;0;170;0m░░[0;38;2;170;170;170m        [0;38;2;85;255;85;48;2;0;170;0m░░[0;38;2;170;170;170m   [0;38;2;85;255;85;48;2;0;170;0m░░[0;38;2;170;170;170m [0;38;2;85;255;85;48;2;0;170;0m░░[0;38;2;170;170;170m [0;38;2;85;255;85;48;2;0;170;0m░░[0;38;2;170;170;170m [0;38;2;85;255;85;48;2;0;170;0m░░[0;38;2;170;170;170m [0;38;2;85;255;85;48;2;0;170;0m░░[0;38;2;0;170;0m▄[0;38;2;85;255;85;48;2;0;170;0m░░[0;38;2;170;170;170m [0m
		[0;38;2;85;255;85;48;2;0;170;0m░░[0;38;2;170;170;170m [0;38;2;85;255;85;48;2;0;170;0m░░[0;38;2;170;170;170m [0;38;2;85;255;85;48;2;0;170;0m░░[0;38;2;170;170;170m [0;38;2;85;255;85;48;2;0;170;0m░░[0;38;2;170;170;170m [0;38;2;85;255;85;48;2;0;170;0m░░[0;38;2;170;170;170m [0;38;2;85;255;85;48;2;0;170;0m░░[0;38;2;170;170;170m [0;38;2;85;255;85;48;2;0;170;0m░░[0;38;2;170;170;170m [0;38;2;0;170;0m▄▄[0;38;2;170;170;170m [0;38;2;85;255;85;48;2;0;170;0m░░[0;38;2;170;170;170m [0;38;2;85;255;85;48;2;0;170;0m░░[0;38;2;170;170;170m [0;38;2;85;255;85;48;2;0;170;0m░░[0;38;2;170;170;170m       [0;38;2;85;255;85;48;2;0;170;0m░░[0;38;2;170;170;170m [0;38;2;85;255;85;48;2;0;170;0m░░[0;38;2;170;170;170m [0;38;2;85;255;85;48;2;0;170;0m░░[0;38;2;170;170;170m        [0;38;2;85;255;85;48;2;0;170;0m░░[0;38;2;170;170;170m   [0;38;2;85;255;85;48;2;0;170;0m░░[0;38;2;170;170;170m [0;38;2;85;255;85;48;2;0;170;0m░░[0;38;2;170;170;170m [0;38;2;85;255;85;48;2;0;170;0m░░[0;38;2;170;170;170m [0;38;2;85;255;85;48;2;0;170;0m░░[0;38;2;170;170;170m [0;38;2;85;255;85;48;2;0;170;0m░░[0;38;2;170;170;170m [0;38;2;0;170;0m▄▄[0;38;2;170;170;170m [0m
		[0;38;2;0;170;0m██[0;38;2;170;170;170m [0;38;2;0;170;0m██[0;38;2;170;170;170m [0;38;2;0;170;0m██[0;38;2;170;170;170m [0;38;2;0;170;0m██[0;38;2;170;170;170m [0;38;2;0;170;0m▀█[0;38;2;170;170;170m [0;38;2;0;170;0m█▀[0;38;2;170;170;170m [0;38;2;0;170;0m██[0;38;2;170;170;170m [0;38;2;0;170;0m██[0;38;2;170;170;170m [0;38;2;0;170;0m██[0;38;2;170;170;170m [0;38;2;0;170;0m██[0;38;2;170;170;170m [0;38;2;0;170;0m██[0;38;2;170;170;170m [0;38;2;0;170;0m█[0;38;2;170;170;170m     [0;38;2;0;170;0m██[0;38;2;170;170;170m [0;38;2;0;170;0m██[0;38;2;170;170;170m [0;38;2;0;170;0m██[0;38;2;170;170;170m        [0;38;2;0;170;0m██▄█[0;38;2;170;170;170m [0;38;2;0;170;0m██[0;38;2;170;170;170m [0;38;2;0;170;0m██[0;38;2;170;170;170m [0;38;2;0;170;0m██[0;38;2;170;170;170m [0;38;2;0;170;0m██[0;38;2;170;170;170m [0;38;2;0;170;0m██[0;38;2;170;170;170m [0;38;2;0;170;0m██[0;38;2;170;170;170m [0m
		[0;38;2;0;170;0m▀▀[0;38;2;170;170;170m [0;38;2;0;170;0m▀▀[0;38;2;170;170;170m  [0;38;2;0;170;0m▀▀▀▀[0;38;2;170;170;170m   [0;38;2;0;170;0m▀[0;38;2;170;170;170m    [0;38;2;0;170;0m▀▀▀▀[0;38;2;170;170;170m [0;38;2;0;170;0m▀▀[0;38;2;170;170;170m [0;38;2;0;170;0m▀▀[0;38;2;170;170;170m  [0;38;2;0;170;0m▀▀▀[0;38;2;170;170;170m      [0;38;2;0;170;0m▀▀▀[0;38;2;170;170;170m  [0;38;2;0;170;0m▀▀[0;38;2;170;170;170m        [0;38;2;0;170;0m▀▀▀▀[0;38;2;170;170;170m  [0;38;2;0;170;0m▀▀▀[0;38;2;170;170;170m   [0;38;2;0;170;0m▀▀▀▀[0;38;2;170;170;170m  [0;38;2;0;170;0m▀▀▀▀[0;38;2;170;170;170m [0m
		""";

	private static String[] TREE_TEMPLATE;
	private static final int TREE_HEIGHT = 12;
	private static final AtomicBoolean running = new AtomicBoolean(true);

	public static void main(String[] args) throws Exception {
		Terminal terminal = TerminalBuilder.builder()
			.system(true)
			.jna(true)
			.build();

		LineReader reader = LineReaderBuilder.builder()
			.terminal(terminal)
			.build();

		Random rand = new Random();

		TREE_TEMPLATE = generateTree(TREE_HEIGHT);

		terminal.writer().print("\u001B[2J");
		terminal.writer().print("\u001B[H");
		terminal.flush();

		boolean supportsAnsi = !terminal.getType().contains("dumb");

		String[] logoLines = AOC_LOGO.stripTrailing().split("\n");
		int logoHeight = logoLines.length;

		for (String line : logoLines) {
			terminal.writer().println(line);
		}

		terminal.flush();

		int treeStartLine = logoHeight + 2;
		int inputStartLine = treeStartLine + TREE_TEMPLATE.length + 1;

		terminal.writer().print(
			String.format("\u001B[%d;1H", inputStartLine)
		);
		terminal.flush();

		Thread anim = null;

		if (supportsAnsi) {
			anim = new Thread(
				() -> animateTree(terminal, rand, treeStartLine)
			);

			anim.setDaemon(true);
			anim.start();
		}
		else {
			for (String line : TREE_TEMPLATE) {
				terminal.writer().println(colorize(line, rand));
			}

			terminal.flush();
		}

		try {
			while (true) {
				Integer year = readInt(
					reader,
					"Enter year (e.g., 2025) or 'exit': ",
					0,
					Integer.MAX_VALUE
				);

				if (year == null) {
					break;
				}

				Integer day = readInt(
					reader,
					"Enter day (1-12) or 'exit': ",
					1,
					12
				);

				if (day == null) {
					break;
				}

				Integer part = readInt(
					reader,
					"Enter part (1 or 2) or 'exit': ",
					1,
					2
				);

				if (part == null) {
					break;
				}

				String className = String.format(
					"com.lazar.adventofcode.adventofcode%d.day%02d.Day%02dPart%d",
					year,
					day,
					day,
					part
				);

				running.set(false);

				if (anim != null) {
					anim.interrupt();
				}

				try {
					Class<?> clazz = Class.forName(className);
					App app = (App) clazz.getDeclaredConstructor().newInstance();

					terminal.writer().println(
						"\nRunning " + className + "...\n"
					);
					terminal.flush();

					app.run();

					terminal.writer().println("\nDone!");
					terminal.flush();
				}
				catch (ClassNotFoundException e) {
					terminal.writer().println(
						"\nClass not found: " + className
					);
					terminal.flush();
				}
				catch (Exception e) {
					terminal.writer().println(
						"\nError running class: "
							+ e.getCause()
							+ " "
							+ e.getMessage()
					);

					e.printStackTrace(terminal.writer());
					terminal.flush();
				}

				break;
			}
		}
		catch (UserInterruptException e) {
			terminal.writer().println(
				"\n⏹ Program interrupted. Exiting..."
			);
			terminal.flush();
		}
		finally {
			running.set(false);

			if (anim != null) {
				anim.interrupt();
			}

			Thread.sleep(50);

			terminal.writer().print("\u001B[?25h");
			terminal.flush();

			terminal.close();
		}
	}

	private static Integer readInt(
		LineReader reader,
		String prompt,
		int min,
		int max
	) {
		while (true) {
			String input = safeReadInput(reader, prompt);

			if (input == null || input.equalsIgnoreCase("exit")) {
				return null;
			}

			try {
				int value = Integer.parseInt(input.trim());

				if (value < min || value > max) {
					System.out.println(
						RED
							+ "Value must be between "
							+ min
							+ " and "
							+ max
							+ RESET
					);
				}
				else {
					return value;
				}
			}
			catch (NumberFormatException e) {
				System.out.println(
					RED
						+ "Please enter a valid number."
						+ RESET
				);
			}
		}
	}

	private static String colorize(String line, Random rand) {
		StringBuilder sb = new StringBuilder();

		for (char c : line.toCharArray()) {
			if (c == '*') {
				if (rand.nextInt(6) == 0) {
					String color =
						ORNAMENT_COLORS[
							rand.nextInt(ORNAMENT_COLORS.length)
							];

					sb.append(color)
						.append('o')
						.append(RESET);
				}
				else {
					sb.append(GREEN)
						.append('*')
						.append(RESET);
				}
			}
			else if (c == '|') {
				sb.append(YELLOW)
					.append('|')
					.append(RESET);
			}
			else {
				sb.append(c);
			}
		}

		return sb.toString();
	}

	private static String safeReadInput(
		LineReader reader,
		String prompt
	) {
		try {
			return reader.readLine(prompt);
		}
		catch (UserInterruptException e) {
			return null;
		}
	}

	private static void animateTree(
		Terminal terminal,
		Random rand,
		int treeStartLine
	) {
		try {
			terminal.writer().print("\u001B[?25l");
			terminal.flush();

			while (running.get()) {
				Thread.sleep(300);

				terminal.writer().print("\u001B[s");

				for (int i = 0; i < TREE_TEMPLATE.length; i++) {
					terminal.writer().print(
						String.format(
							"\u001B[%d;1H",
							treeStartLine + i
						)
					);

					terminal.writer().print("\u001B[2K");
					terminal.writer().print(
						colorize(TREE_TEMPLATE[i], rand)
					);
				}

				terminal.writer().print("\u001B[u");
				terminal.flush();
			}
		}
		catch (InterruptedException ignored) {
		}
	}

	private static String[] generateTree(int height) {
		int width = height * 2 - 1;
		String[] tree = new String[height + 2];

		for (int i = 0; i < height; i++) {
			int stars = i * 2 + 1;
			int padding = (width - stars) / 2;

			String str =
				" ".repeat(Math.max(0, padding))
					+ "*".repeat(Math.max(0, stars))
					+ " ".repeat(Math.max(0, padding));

			tree[i] = str;
		}

		String trunk =
			" ".repeat((width - 3) / 2)
				+ "|||"
				+ " ".repeat((width - 3) / 2);

		tree[height] = trunk;
		tree[height + 1] = trunk;

		return tree;
	}
}