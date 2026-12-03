package com.github.crystalskulls.aoc._2025.day2;

import com.github.crystalskulls.aoc.common.FileReader;
import com.github.crystalskulls.aoc.common.Puzzle;
import com.google.common.base.Strings;
import com.google.common.collect.Sets;

import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class Day2 extends Puzzle {

    List<Range> ranges = new ArrayList<>();

    public Day2() {
        this.inputFile = "src/main/java/com/github/crystalskulls/aoc/_2025/day2/input.txt";
    }

    @Override
    protected void solvePart1() {
        long sum = 0;
        for (Range range : ranges) {
            for (long i = range.firstId; i <= range.lastId; i++) {
                String s = String.valueOf(i);
                if(s.length() % 2 != 0) continue;
                sum += Objects.equals(s.substring(0, s.length() / 2), s.substring(s.length() / 2)) ? i : 0;
            }
        }
        System.out.println("Part 1: " + sum);
    }

    @Override
    protected void solvePart2() {
        long sum = 0;
        for (Range range : ranges) {
            for (long number = range.firstId; number <= range.lastId; number++) {
                String s = String.valueOf(number);
                for (int j = 1; j < s.length(); j++) {
                    String h = s.substring(0, j);
                    if(s.length() % h.length() != 0) continue;
                    String e = Strings.repeat(h, (s.length() + j) / h.length()).substring(0, s.length());
                    if(Objects.equals(e, s)) {
                        sum += Long.parseLong(s);
                        break;
                    }
                }
            }
        }
        System.out.println("Part 2: " + sum);
        //22579039734, 20077272987
    }

    @Override
    protected void readInputData(String inputFile) {
        for (String s : FileReader.read(inputFile).split(",")) {
            String[] ranges = s.split("-");
            this.ranges.add(new Range(Long.parseLong(ranges[0]), Long.parseLong(ranges[1])));
        }

    }

    record Range(long firstId, long lastId) {}
}
