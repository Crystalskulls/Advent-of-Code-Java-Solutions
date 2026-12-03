package com.github.crystalskulls.aoc._2026.day1;

import com.github.crystalskulls.aoc.common.FileReader;
import com.github.crystalskulls.aoc.common.Puzzle;

import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

public class Day1 extends Puzzle {

    private List<String> ids;
    public Day1() {
        this.inputFile = "src/main/java/com/github/crystalskulls/aoc/_2026/day1/input.txt";
    }

    @Override
    protected void solvePart1() {
        System.out.printf("Part 1: %s\n", calculateResult(Comparator.reverseOrder()));
    }

    @Override
    protected void solvePart2() {
        System.out.printf("Part 2: %s\n", calculateResult(Comparator.naturalOrder()));
    }

    @Override
    protected void readInputData(String inputFile) {
        ids = FileReader.readAllLines(inputFile);
    }

    private Map<String, Integer> countIds() {
        Map<String, Integer> idMap = new HashMap<>();
        ids.forEach(id -> idMap.merge(id, 1, Integer::sum));
        return idMap;
    }

    private long calculateResult(Comparator<Integer> comparator) {
        return countIds().entrySet().stream()
                .sorted(Map.Entry.comparingByValue(comparator))
                .limit(3)
                .mapToLong(entry -> Long.parseLong(entry.getKey()))
                .reduce(1L, (a, b) -> a * b);
    }
}
