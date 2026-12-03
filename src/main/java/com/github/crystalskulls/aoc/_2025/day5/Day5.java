package com.github.crystalskulls.aoc._2025.day5;

import com.github.crystalskulls.aoc.common.FileReader;
import com.github.crystalskulls.aoc.common.Puzzle;
import lombok.AllArgsConstructor;
import org.jetbrains.annotations.NotNull;

import java.util.*;

public class Day5 extends Puzzle {

    SortedSet<Range> ranges = new TreeSet<>();
    List<Long> ingredientIds = new ArrayList<>();

    public Day5() {
        this.inputFile = "src/main/java/com/github/crystalskulls/aoc/_2025/day5/input.txt";
    }

    @Override
    protected void solvePart1() {
        int c = 0;
        for (Long ingredientId : ingredientIds) {
            for (Range range : ranges) {
                if(ingredientId >= range.start && ingredientId <= range.end) {
                    c++;
                    break;
                }
            }
        }
        System.out.println("Part 1: " + c);
    }

    @Override
    protected void solvePart2() {
        Iterator<Range> it = ranges.iterator();
        Range lastRange = it.next();
        long c = lastRange.end - lastRange.start + 1;
        long maxEnd = lastRange.end;
        System.out.print(lastRange);
        System.out.println(" = " + c);
        while(it.hasNext()) {
            maxEnd = Math.max(lastRange.end, maxEnd);
            lastRange.end = maxEnd;
            Range currentRange = it.next();
            if(currentRange.start < lastRange.end && currentRange.end > lastRange.end) {
                c += currentRange.start - lastRange.end + currentRange.end - currentRange.start;
                System.out.print(currentRange);
                System.out.println("* = " + (currentRange.start - lastRange.end + currentRange.end - currentRange.start));
            } else if(currentRange.end > lastRange.end && currentRange.start == lastRange.end) {
                c += currentRange.end - currentRange.start;
                System.out.print(currentRange);
                System.out.println("+ = " + (currentRange.end - currentRange.start + 1));
            } else if(currentRange.end > lastRange.end) {
                c += currentRange.end - currentRange.start + 1;
                System.out.print(currentRange);
                System.out.println("+ = " + (currentRange.end - currentRange.start + 1));
            }
            lastRange = currentRange;
        }
        System.out.println();
        System.out.println("Part 2: " + c);
    }// 334291616815648 344378119285354, 344378119285366 zu hoch

    @Override
    protected void readInputData(String inputFile) {
        List<String> lines = FileReader.readAllLines(inputFile);
        for (String line : lines) {
            if(line.isBlank()) {
                continue;
            }
            if(line.contains("-")) {
                String[] range = line.split("-");
                ranges.add(new Range(Long.parseLong(range[0]), Long.parseLong(range[1])));
            } else {
                ingredientIds.add(Long.parseLong(line));
            }
        }
    }

    @AllArgsConstructor
    class Range implements Comparable<Range> {
        long start;
        long end;

        @Override
        public int compareTo(@NotNull Day5.Range range) {
            int r = Long.compare(this.start, range.start);
            if(r == 0) {
                return Long.compare(this.end, range.end);
            }
            return r;
        }

        @Override
        public String toString() {
            return String.format("%d-%d", this.start, this.end);
        }
    };
}
