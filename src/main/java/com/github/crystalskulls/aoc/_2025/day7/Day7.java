package com.github.crystalskulls.aoc._2025.day7;

import com.github.crystalskulls.aoc.common.FileReader;
import com.github.crystalskulls.aoc.common.Puzzle;
import org.apache.commons.math3.geometry.euclidean.twod.Vector2D;

import java.util.*;

public class Day7 extends Puzzle {

    Map<Vector2D, String> diagram = new HashMap<>();
    Vector2D startCoordinate;
    Set<Vector2D> splitCoordinates = new HashSet<>();

    public Day7() {
        this.inputFile = "src/main/java/com/github/crystalskulls/aoc/_2025/day7/input.txt";
    }

    @Override
    protected void solvePart1() {
        Queue<Vector2D> queue = new LinkedList<>();
        queue.add(startCoordinate);

        while (!queue.isEmpty()) {
            Vector2D nextCoordinate = queue.poll();
            while (true) {
                nextCoordinate = nextCoordinate.add(new Vector2D(0, 1));
                String c = diagram.get(nextCoordinate);
                if (c == null) {
                    break;
                }
                if (c.equals("^")) {
                    Vector2D left = nextCoordinate.add(new Vector2D(-1, 0));
                    Vector2D right = nextCoordinate.add(new Vector2D(1, 0));
                    if(splitCoordinates.add(nextCoordinate)) {
                        queue.add(left);
                        queue.add(right);
                    }
                    break;
                }
            }
        }
        System.out.println("Part 1: " + splitCoordinates.size());
    }

    @Override
    protected void solvePart2() {
        System.out.println("Part 2: ");
    }

    @Override
    protected void readInputData(String inputFile) {
        List<String> lines = FileReader.readAllLines(inputFile);
        for (int y = 0; y < lines.size(); y++) {
            String[] charachters = lines.get(y).split("");
            for (int x = 0; x < charachters.length; x++) {
                Vector2D vector2D = new Vector2D(x, y);
                String c = charachters[x];
                if(c.equals("S")) {
                    startCoordinate = vector2D;
                }
                diagram.put(vector2D, c);
            }
        }
    }
}
