package com.adventcode.day4;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.HashMap;
import java.util.stream.Collectors;

public class PerilousPier2 {

    public static void main(String[] args) throws IOException {
        String input = Files.readString(Path.of(args[0]));
        String barcode = Arrays.asList(input.split("\\r?\\n")).stream().collect(Collectors.joining());

        System.out.print("Required instructions: " + getMinInstructions(barcode));

    }

    private static int getMinInstructions(String barcode) {
        for (int i = 1; i < barcode.length(); i++) {
            boolean minInstructionsFound = false;
            var colors = new HashMap<Integer, Character>();

            for (int j = 0; j < barcode.length(); j++) {
                if (barcode.charAt(j) == '?') {
                    continue;
                }

                int slot = j % i;
                char color = barcode.charAt(j);
                if (!colors.containsKey(slot)) {
                    colors.put(slot, color);
                } else if (colors.get(slot) != color) {
                    minInstructionsFound = true;
                    break;
                }

            }

            if (!minInstructionsFound) {
                return i;
            }
        }

        return barcode.length();
    }

}
