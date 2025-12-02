package place.sita.aoc2025;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Day01_A {

	public static void main(String[] args) throws IOException {
		List<String> lines = Files.readAllLines(Path.of("inputs/day01.txt"));
		System.out.println("Result: " + execute(lines));
	}

	public static int execute(List<String> lines) {
		enum LeftRight {
			L,
			R,
		}

		int position = 50;
		record Rotation(LeftRight leftRight, int distance) {
		}
		Pattern pattern = Pattern.compile("(\\w)(\\d+)");

		List<Rotation> rotations = lines.stream()
			.map(line -> {
				Matcher matcher = pattern.matcher(line);
				if (!matcher.find()) throw new RuntimeException("Invalid line: " + line);
				return new Rotation(LeftRight.valueOf(matcher.group(1)), Integer.parseInt(matcher.group(2)));
			})
			.toList();

		int equalZeroTimes = 0;

		for (Rotation rotation : rotations) {
			position += rotation.leftRight == LeftRight.L ? -rotation.distance : rotation.distance;
			position = (position + 100) % 100;
			if (position == 0) equalZeroTimes++;
		}

		return equalZeroTimes;
	}

}
