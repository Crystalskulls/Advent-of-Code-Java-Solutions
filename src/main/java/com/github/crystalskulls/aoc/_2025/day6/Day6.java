package com.github.crystalskulls.aoc._2025.day6;

import com.github.crystalskulls.aoc.common.FileReader;
import com.github.crystalskulls.aoc.common.Puzzle;
import org.checkerframework.checker.units.qual.A;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Day6 extends Puzzle {

    List<List<Long>> problems = new ArrayList<>();
    String[] operators;

    public Day6() {
        this.inputFile = "src/main/java/com/github/crystalskulls/aoc/_2025/day6/input.txt";
    }

    @Override
    protected void solvePart1() {
        long c = 0;
        for (int i = 0; i < operators.length; i++) {
            if("+".equals(operators[i])) {
                c += problems.get(i).stream().mapToLong(Long::longValue).sum();
            } else {
                c += problems.get(i).stream().reduce(1L, (a, b) -> a * b);
            }
        }
        System.out.println("Part 1: " + c);
    }

    @Override
    protected void solvePart2() {
        List<String> lines = FileReader.readAllLines(inputFile);
        operators = lines.getLast().split("");
        List<Long> numbers = new ArrayList<>();
        long sum = 0L;
        for (int i = operators.length -1 ; i >= 0; i--) {
            StringBuilder sb = new StringBuilder();
            for (String line : lines) {
                if(line.contains("*")) {
                    continue;
                }
                sb.append(line.split("")[i]);
            }
            String s = sb.toString().trim();
            if(!s.isBlank()) {
                numbers.add(Long.parseLong(s));
            }
            if("*".equals(operators[i])) {
                sum += numbers.stream().reduce(1L, (a, b) -> a * b);
                numbers = new ArrayList<>();
            }
            if("+".equals(operators[i])) {
                sum += numbers.stream().mapToLong(Long::longValue).sum();
                numbers = new ArrayList<>();
            }
        }
        System.out.println("Part 2: " + sum);
    }

    @Override
    protected void readInputData(String inputFile) {
        List<String> lines = FileReader.readAllLines(inputFile);
        operators = lines.getLast().replace(" ", "").split("");
        for (int i = 0; i < operators.length; i++) {
            problems.add(new ArrayList<>());
        }
        Pattern pattern = Pattern.compile("\\d+");
        for (String line : lines) {
            if(line.contains("*")) {
                continue;
            }
            Matcher matcher = pattern.matcher(line);
            for (int i = 0; i < operators.length; i++) {
                matcher.find();
                problems.get(i).add(Long.parseLong(matcher.group()));
            }
        }
    }
}
