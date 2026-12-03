package com.github.crystalskulls.aoc._2025.day3;

import com.github.crystalskulls.aoc.common.FileReader;
import com.github.crystalskulls.aoc.common.Puzzle;
import org.checkerframework.checker.units.qual.A;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Stack;

public class Day3 extends Puzzle {

    List<Bank> banks = new ArrayList<>();

    public Day3() {
        this.inputFile = "src/main/java/com/github/crystalskulls/aoc/_2025/day3/input.txt";
    }

    @Override
    protected void solvePart1() {
        System.out.println("Part 1: " + banks.stream().map(bank -> bank.maximumJoltage).mapToInt(Integer::intValue).sum());
    }// 16772, 17034

    @Override
    protected void solvePart2() {
        System.out.println("Part 2: " + banks.stream().map(bank -> bank.maximumJoltage2).mapToLong(Long::longValue).sum());
    }

    @Override
    protected void readInputData(String inputFile) {
        banks = FileReader
                .readAllLines(inputFile)
                .stream()
                .map(line -> line.split(""))
                .map(joltages -> new Bank(Arrays.stream(joltages).mapToInt(Integer::parseInt).mapToObj(Battery::new).toList()))
                .toList();
    }

    record Battery(int joltage) {}

    class Bank {
        List<Battery> batteries;
        int maximumJoltage = 0;
        long maximumJoltage2 = 0;

        Bank(List<Battery> batteries) {
            this.batteries = batteries;
            maximumJoltage = calculateMaximumJoltage();
            maximumJoltage2 = calculateMaximumJoltage2();
        }

        int calculateMaximumJoltage() {
            Battery batteryOne = new Battery(0);
            Battery batteryTwo = batteries.getLast();
            for (int i = batteries.size() - 2; i >= 0; i--) {
                Battery currentBattery = batteries.get(i);
                Battery currentBatteryOne = batteryOne;
                if(currentBattery.joltage >= batteryOne.joltage) {
                    batteryOne = currentBattery;
                    if(currentBatteryOne.joltage > batteryTwo.joltage) {
                        batteryTwo = currentBatteryOne;
                    }
                }
            }
            return Integer.parseInt(String.format("%d%d", batteryOne.joltage, batteryTwo.joltage));
        }

        long calculateMaximumJoltage2() {
            Stack<Integer> stack = new Stack<>();
            for (int i = 0; i < batteries.size(); i++) {
                int remaining = batteries.size() - 1 - i;
                if(i == 0) {
                    stack.push(batteries.getFirst().joltage);
                    continue;
                }
                Battery currentBattery = batteries.get(i);
                int r = remaining + stack.size();
                if(r >= 12 && remaining > 0) {
                    while(!stack.isEmpty() && currentBattery.joltage > stack.peek()) {
                        stack.pop();
                    }
                }
                stack.push(currentBattery.joltage);
            }
            StringBuilder s = new StringBuilder();
            for (Integer i : stack) {
                s.append(i);
            }
            System.out.println(s);
            return Long.parseLong(s.substring(0, 12));
        }
    }// 99110038059425, 99110038058602 zu klein,
}
