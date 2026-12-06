package se.anders_raberg.adventofcode2026;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.Comparator;
import java.util.Map;
import java.util.Set;
import java.util.function.Function;
import java.util.logging.Logger;
import java.util.stream.Collectors;

public class Day01 {
    private static final Logger LOGGER = Logger.getLogger(Day01.class.getName());

    private Day01() {
    }

    public static void run() throws IOException {
        Set<Map.Entry<Integer, Long>> values = Files.readAllLines(Paths.get("inputs/input1.txt")).stream() //
                .map(Integer::parseInt) //
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting())).entrySet();

        Integer part1 = values.stream() //
                .sorted(Map.Entry.comparingByValue(Comparator.reverseOrder())) //
                .limit(3) //
                .map(Map.Entry::getKey) //
                .reduce(1, Math::multiplyExact);

        Integer part2 = values.stream() //
                .sorted(Map.Entry.comparingByValue()) //
                .limit(3) //
                .map(Map.Entry::getKey) //
                .reduce(1, Math::multiplyExact);

        LOGGER.info(() -> "Part 1: %d".formatted(part1));
        LOGGER.info(() -> "Part 2: %d".formatted(part2));
    }

}
