package com.adventcode.day2;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class FulminatingFarmland2 {

    private static final Map<Character, Integer> pattern = Map.of('r', 1, 'o', 2, 'y', 3, 'g', 4, 'b', 5, 'v', 6);
    private static final List<Character> ordererPattern = List.of('r', 'v', 'b', 'g', 'y', 'o');

    public static void main(String[] args) throws IOException {
        String input = Files.readString(Path.of(args[0]));
        Character[] program = input.chars().mapToObj(c -> (char) c).toArray(Character[]::new);

        Map<Character, Integer> charCount = new HashMap<>();
        for (Character c : program) {
            charCount.merge(c, 1, Integer::sum);
        }

        List<Character> list = new ArrayList<>();
        for (Character c : ordererPattern) {
            for (int i = 0; i < charCount.getOrDefault(c, 0); i++) {
                list.add(c);
            }
        }

        System.out.println("Max distance: " + distance(list));

    }

    private static int distance(List<Character> list) {
        int pos = 1; // Start at the beginning
        int distance = 0;

        for (Character c : list) {
            int nextPos = pattern.get(c);
            if (pos < nextPos) {
                distance += nextPos - pos;
            } else {
                distance += pattern.size() - pos + nextPos;
            }
            pos = nextPos;
        }

        return distance;
    }
}