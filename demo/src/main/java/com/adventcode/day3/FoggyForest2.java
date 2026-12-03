package com.adventcode.day3;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class FoggyForest2 {

    private record Tuple(int rowCell, int columnCell) {
    }

    public static void main(String[] args) throws IOException {
        String input = Files.readString(Path.of(args[0]));
        List<String> rows = Arrays.asList(input.split("\\r?\\n"));

        Set<Tuple> tuples = new HashSet<>();
        for (int i = 0; i < rows.size(); i++) {
            String row = rows.get(i);
            for (int j = 0; j < row.length(); j++) {
                if (row.charAt(j) == '#') {
                    tuples.add(new Tuple(i, j));
                }
            }
        }

        Set<String> squares = new HashSet<>();

        for (Tuple a : tuples) {
            for (Tuple b : tuples) {
                if (a.equals(b)) {
                    continue;
                }

                int dr = b.rowCell() - a.rowCell();
                int dc = b.columnCell() - a.columnCell();

                int pr = -dc;
                int pc = dr;

                Tuple c = new Tuple(b.rowCell() + pr, b.columnCell() + pc);
                Tuple d = new Tuple(a.rowCell() + pr, a.columnCell() + pc);

                if (tuples.contains(c) && tuples.contains(d)) {
                    List<Tuple> corners = new ArrayList<>(List.of(a, b, c, d));
                    corners.sort(Comparator
                            .comparingInt(Tuple::rowCell)
                            .thenComparingInt(Tuple::columnCell));
                    squares.add(corners.toString());
                }
            }
        }

        System.out.println("Squares: " + squares.size());
    }

}