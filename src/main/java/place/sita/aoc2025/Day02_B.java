package place.sita.aoc2025;

import java.io.IOException;
import java.math.BigDecimal;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class Day02_B {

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
				if (!isValidId(v + "")) {
					sumInvalid = sumInvalid.add(BigDecimal.valueOf(v));
				}
			}
		}

		return sumInvalid;
	}

	private static boolean isValidId(String stringId) {
		// this very likely can be optimized further
		int length = stringId.length();
		for (int i = 1; i < length; i++) {
			if (length % i != 0) {
				continue;
			}

			int repeat = length / i;
			String subString = stringId.substring(0, i);
			String repeatedString = subString.repeat(repeat);
			if (stringId.equals(repeatedString) && repeat >= 2) {
				return false;
			}
		}

		return true;
	}

}
