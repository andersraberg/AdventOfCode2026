package se.anders_raberg.adventofcode2026;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.List;
import java.util.logging.Logger;

public class Day01 {
    private static final Logger LOGGER = Logger.getLogger(Day01.class.getName());

    private Day01() {
    }

    public static void run() throws IOException {
        List<String> rotations = Files.readAllLines(Paths.get("inputs/input1.txt")).stream().toList();
        LOGGER.info(rotations.toString());
    }

}