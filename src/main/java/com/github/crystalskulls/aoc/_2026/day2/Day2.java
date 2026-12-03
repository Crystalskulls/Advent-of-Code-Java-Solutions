package com.github.crystalskulls.aoc._2026.day2;

import com.github.crystalskulls.aoc.common.FileReader;
import com.github.crystalskulls.aoc.common.Puzzle;

import java.util.*;
import java.util.stream.Collectors;

public class Day2 extends Puzzle {

    private char[] program;
    public Day2() {
        this.inputFile = "src/main/java/com/github/crystalskulls/aoc/_2026/day2/input.txt";
    }

    @Override
    protected void solvePart1() {
        int distance = calculateDistance(program);
        System.out.printf("Part 1: %s\n", distance);
    }

    private int calculateDistance(char[] program) {
        var waypoints = Map.of(
                'r', 1,
                'o', 2,
                'y', 3,
                'g', 4,
                'b', 5,
                'v', 6
        );
        int distance = 0;
        int maxDistancePerInstruction = waypoints.size();
        int currentWaypoint = waypoints.get('r');
        for (char waypoint : program) {
            int nextWaypoint = waypoints.get(waypoint);
            if (currentWaypoint == maxDistancePerInstruction) {
                distance += nextWaypoint;
            }
            else if (nextWaypoint > currentWaypoint) {
                distance += nextWaypoint - currentWaypoint;
            } else {
                distance += maxDistancePerInstruction - currentWaypoint + nextWaypoint;
            }
            currentWaypoint = nextWaypoint;
        }
        return distance;
    }

    @Override
    protected void solvePart2() {
        var nextBestWaypoints = new char[]{'r', 'v', 'b', 'g', 'y', 'o'};
        var rearrangedWaypoints = new ArrayList<Character>();
        for (char nextBestWaypoint : nextBestWaypoints) {
            for (char waypoint : program) {
                if(waypoint == nextBestWaypoint) {
                    rearrangedWaypoints.add(waypoint);
                }
            }
        }
        char[] rearrangedProgram = new char[rearrangedWaypoints.size()];
        for (int i = 0; i < rearrangedWaypoints.size(); i++) {
            rearrangedProgram[i] = rearrangedWaypoints.get(i);
        }
        System.out.printf("Part 2: %s\n", calculateDistance(rearrangedProgram));
    }

    @Override
    protected void readInputData(String inputFile) {
        program = FileReader.readAllChars(inputFile);
    }
}
