package se.anders_raberg.adventofcode2026;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.Comparator;
import java.util.logging.Logger;
import java.util.stream.Collectors;

public class Day02 {
    private static final Logger LOGGER = Logger.getLogger(Day02.class.getName());
    private static final String WAYPOINTS = "roygbv";
    private static final String BEST_PROGRAM_ORDER = "rvbgyo";
    private static final Comparator<Character> COMPARATOR = Comparator.comparingInt(BEST_PROGRAM_ORDER::indexOf);

    private Day02() {
    }

    public static void run() throws IOException {
        String program = new String(Files.readAllBytes(Paths.get("inputs/input2.txt"))).trim();
        LOGGER.info(() -> "Part 1: %d".formatted(countDistance(program)));
        LOGGER.info(() -> "Part 2: %d".formatted(countDistance(reorder(program))));
    }

    private static String reorder(String str) {
        return str.chars().mapToObj(c -> (char) c).sorted(COMPARATOR).map(String::valueOf)
                .collect(Collectors.joining());
    }

    private static int countDistance(String program) {
        int counter = 0;
        int pointer = 0;

        for (int i = 0; i < program.length(); i++) {
            char c = program.charAt(i);
            do {
                pointer = (pointer + 1) % WAYPOINTS.length();
                counter++;
            } while (c != WAYPOINTS.charAt(pointer));

        }
        return counter;
    }
}
