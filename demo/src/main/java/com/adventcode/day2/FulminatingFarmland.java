package com.adventcode.day2;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Map;

public class FulminatingFarmland {

    private static final Map<Character, Integer> pattern = Map.of('r', 1, 'o', 2, 'y', 3, 'g', 4, 'b', 5, 'v', 6);

    public static void main(String[] args) throws IOException {
        String input = Files.readString(Path.of(args[0]));
        Character[] program = input.chars().mapToObj(c -> (char) c).toArray(Character[]::new);

        int pos = pattern.get('r'); // Start at the beginning
        int distance = 0;

        for (Character c : program) {
            int nextPos = pattern.get(c);
            if (pos < nextPos) {
                distance += nextPos - pos;
            } else {
                distance += pattern.size() - pos + nextPos;
            }
            pos = nextPos;
        }

        System.out.print("Distance: " + distance);

    }
}