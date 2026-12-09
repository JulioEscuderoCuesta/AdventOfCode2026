package com.adventcode.day5;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.function.Function;

public class RhythmicFactory {

    public static void main(String[] args) throws IOException {
        List<Function<Long, Long>> buttons = Arrays
                .asList(Files.readString(Path.of(args[0])).replace("[", "").replace("]", "").split(" "))
                .stream()
                .map(RhythmicFactory::apply)
                .toList();

        Set<Long> visited = new HashSet<>(Set.of(0L));
        Set<Long> current = new HashSet<>(Set.of(0L));

        for (int i = 0; i < 3; i++) {
            Set<Long> next = new HashSet<>();
            for (Long l : current) {
                for (Function<Long, Long> button : buttons) {
                    long k = button.apply(l);
                    if (visited.add(k)) {
                        next.add(k);
                    }
                }
            }
            current = next;
        }

        Long result = visited.stream().mapToLong(Long::longValue).sum();
        System.out.print("Sum: " + result);
    }

    private static Function<Long, Long> apply(String op) {
        if (op.equals("oct")) {
            return v -> octal(v);
        } else if (op.equals("bksp")) {
            return v -> bksp(v);
        } else if (op.startsWith("*")) {
            Long number = Long.valueOf(op.substring(1));
            return v -> v * number;
        } else if (op.startsWith("/")) {
            Long number = Long.valueOf(op.substring(1));
            return v -> v / number;
        } else if (op.contains("->")) {
            String[] parts = op.split("->");
            return v -> replace(v, parts[0], parts[1]);
        } else { // Only number
            return v -> append(v, op);
        }
    }

    private static Long octal(Long v) {
        String octalString = Long.toOctalString(v);
        return Long.valueOf(octalString);
    }

    private static Long bksp(Long v) {
        return v / 10;
    }

    private static Long replace(Long v, String a, String b) {
        String result = String.valueOf(v).replace(a, b).replaceFirst("^0+(?!$)", "");
        return Long.valueOf(result);
    }

    private static Long append(Long v, String number) {
        String result = String.valueOf(v) + number;
        return Long.valueOf(result);
    }
}
