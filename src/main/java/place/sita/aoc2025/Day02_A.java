package place.sita.aoc2025;

import java.io.IOException;
import java.math.BigDecimal;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;


public class Day02_A {

	public static void main(String[] args) throws IOException {
		List<String> lines = Files.readAllLines(Path.of("inputs/day02.txt"));
		System.out.println("Result: " + execute(lines));
	}

	public static BigDecimal execute(List<String> lines) {
		record Range(long start, long end, String startString, String endString) {

		}

		BigDecimal sumInvalid = BigDecimal.ZERO;

		List<String> rangesString = java.util.stream.Stream.of(String.join(",", lines).split(","))
			.filter(x -> !x.isEmpty())
			.toList();
		List<Range> ranges = rangesString.stream()
			.map(rangeString -> {
				String[] split = rangeString.split("-");
				long v1 = Long.parseLong(split[0]);
				long v2 = Long.parseLong(split[1]);
				return new Range(v1, v2, split[0], split[1]);
			})
			.toList();

		for (Range range : ranges) {
			for (long v = range.start; v <= range.end; v++) {
				if(!isValidId(v + "")) {
					sumInvalid = sumInvalid.add(BigDecimal.valueOf(v));
				}
			}
		}

		return sumInvalid;
	}

	private static boolean isValidId(String stringId) {
		if (stringId.length() % 2 == 1) return true;
		String firstHalf = stringId.substring(0, stringId.length() / 2);
		String secondHalf = stringId.substring(stringId.length() / 2);
		return !firstHalf.equals(secondHalf);
	}

}
