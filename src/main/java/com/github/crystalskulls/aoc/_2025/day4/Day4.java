package com.github.crystalskulls.aoc._2025.day4;

import com.github.crystalskulls.aoc.common.FileReader;
import com.github.crystalskulls.aoc.common.Puzzle;
import org.apache.commons.math3.geometry.euclidean.twod.Vector2D;

import java.util.*;

public class Day4 extends Puzzle {

    Map<Vector2D, Boolean> paperRollsMap = new HashMap<>();

    public Day4() {
        this.inputFile = "src/main/java/com/github/crystalskulls/aoc/_2025/day4/input.txt";
    }

    int countNeighbours(Vector2D coordinate) {
        int c = 0;
        c += paperRollsMap.get(coordinate.add(new Vector2D(-1, 0))) == null ? 0 : 1;
        c += paperRollsMap.get(coordinate.add(new Vector2D(-1, -1))) == null ? 0 : 1;
        c += paperRollsMap.get(coordinate.add(new Vector2D(0, -1))) == null ? 0 : 1;
        c += paperRollsMap.get(coordinate.add(new Vector2D(1, -1))) == null ? 0 : 1;
        c += paperRollsMap.get(coordinate.add(new Vector2D(1, 0))) == null ? 0 : 1;
        c += paperRollsMap.get(coordinate.add(new Vector2D(1, 1))) == null ? 0 : 1;
        c += paperRollsMap.get(coordinate.add(new Vector2D(0, 1))) == null ? 0 : 1;
        c += paperRollsMap.get(coordinate.add(new Vector2D(-1, 1))) == null ? 0 : 1;
        return c;
    }

    @Override
    protected void solvePart1() {
        int rollsOfPaper = 0;
        for (Vector2D vector2D : paperRollsMap.keySet()) {
            rollsOfPaper += countNeighbours(vector2D) < 4 ? 1 : 0;
        }
        System.out.println("Part 1: " + rollsOfPaper);
    }

    @Override
    protected void solvePart2() {
        int rollsOfPaper = 0;
        Set<Vector2D> toRemove = new HashSet<>();
        do {
            toRemove = new HashSet<>();
            for (Vector2D vector2D : paperRollsMap.keySet()) {
                if(countNeighbours(vector2D) < 4) {
                    toRemove.add(vector2D);
                }
            }
            rollsOfPaper += toRemove.size();
            toRemove.forEach(vector2D -> paperRollsMap.remove(vector2D));
        } while(!toRemove.isEmpty());
        System.out.println("Part 2: " + rollsOfPaper);
    }

    @Override
    protected void readInputData(String inputFile) {
        List<String> lines = FileReader.readAllLines(inputFile);
        for (int y = 0; y< lines.size(); y++) {
            String line = lines.get(y);
            String[] points = line.split("");
            for (int x = 0; x < points.length; x++) {
                if("@".equals(points[x])) {
                    paperRollsMap.put(new Vector2D(x, y), true);
                }
            }
        }
    }
}
