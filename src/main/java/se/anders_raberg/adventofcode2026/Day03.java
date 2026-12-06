package se.anders_raberg.adventofcode2026;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.*;
import java.util.logging.Logger;

public class Day03 {
    private static final Logger LOGGER = Logger.getLogger(Day03.class.getName());

    private static final Map<Pos, String> GRID = new HashMap<>();
    private static int maxX;
    private static int maxY;

    private record Pos(int x, int y) {
        public Set<Pos> corners(int delta) {
            return Set.of( //
                    new Pos(x, y), //
                    new Pos(x + delta, y), //
                    new Pos(x, y + delta),  //
                    new Pos(x + delta, y + delta));
        }
    }

    private Day03() {
    }

    public static void run() throws IOException {
        List<String> lines = Files.readAllLines(Paths.get("inputs/input3.txt"));
        for (int y = 0; y < lines.size(); y++) {
            String[] row = lines.get(y).trim().split("");
            for (int x = 0; x < row.length; x++) {
                GRID.put(new Pos(x, y), row[x]);
            }
        }

        maxX = GRID.keySet().stream().mapToInt(k -> k.x).max().orElseThrow();
        maxY = GRID.keySet().stream().mapToInt(k -> k.y).max().orElseThrow();

        int totalCounter = 0;

        for (int y = 0; y < maxY; y++) {
            for (int x = 0; x < maxX; x++) {
                totalCounter = totalCounter + countSquares(new Pos(x, y));
            }
        }

        LOGGER.info("Part 1: %d".formatted(totalCounter));
    }

    private static int countSquares(Pos p) {
        int counter = 0;

        for (int delta = 1; delta <= Math.min(maxX, maxY); delta++) {
            if (p.corners(delta).stream().map(GRID::get).allMatch("#"::equals)) {
                counter++;
            }
        }
        return counter;
    }

}
