package com.adventcode.day3;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class FoggyForest {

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

        int result = 0;
        for (Tuple t : tuples) {
            for (int i = 1; i < rows.get(0).length(); i++) {
                Tuple topRightTree = new Tuple(t.rowCell, t.columnCell + i);
                Tuple bottomLeftTree = new Tuple(t.rowCell + i, t.columnCell);
                Tuple bottomRightTree = new Tuple(t.rowCell + i, t.columnCell + i);

                if (tuples.containsAll(List.of(topRightTree, bottomLeftTree, bottomRightTree))) {
                    result++;
                }
            }

        }

        System.out.println("Squares: " + result);
    }

}
