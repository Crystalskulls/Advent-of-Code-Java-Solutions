package com.github.crystalskulls.aoc._2026.day3;

import com.github.crystalskulls.aoc.common.FileReader;
import com.github.crystalskulls.aoc.common.Puzzle;
import org.apache.commons.math3.geometry.euclidean.twod.Vector2D;

import java.util.*;
import java.util.stream.Stream;

public class Day3 extends Puzzle {

    private static final String TREE = "#";
    private int dimension;
    Map<Vector2D, String> treeMap = new HashMap<>();

    public Day3() {
        this.inputFile = "src/main/java/com/github/crystalskulls/aoc/_2026/day3/input.txt";
    }

    @Override
    protected void solvePart1() {
        Set<List<Vector2D>> squares = new HashSet<>();
        for (Vector2D currentVector : treeMap.keySet()) {
            List<List<Vector2D>> tmp = findSquares(currentVector);
            if(!tmp.isEmpty()) {
                squares.addAll(tmp);
            }
        }
        System.out.println("Part 1: " + squares.size());
    }

    @Override
    protected void solvePart2() {
        Set<List<Vector2D>> squares = new HashSet<>(findSquares(treeMap.keySet()));
        System.out.println("Part 2: " + squares.size());
    }

    @Override
    protected void readInputData(String inputFile) {
        List<String> rows = FileReader.readAllLines(inputFile);
        dimension = rows.size();
        for (int x = 0; x < rows.size(); x++) {
            var columns = rows.get(x).split("");
            for (int y = 0; y < columns.length; y++) {
                if(columns[y].equals(TREE)) {
                    treeMap.put(new Vector2D(x, y), TREE);
                }
            }
        }
    }

    private List<List<Vector2D>> findSquares(Set<Vector2D> coordinates) {
        List<Vector2D> squares = new ArrayList<>(coordinates);
        List<List<Vector2D>> r = new ArrayList<>();
        for (int i = 0; i < squares.size(); i++) {
            Vector2D a = squares.get(i);
            for (int j = i + 1; j < squares.size(); j++) {
                Vector2D b = squares.get(j);
                Vector2D ab = b.subtract(a);
                Vector2D c = new Vector2D(b.getX() - ab.getY(), b.getY() + ab.getX());
                Vector2D d = new Vector2D(a.getX() - ab.getY(), a.getY() + ab.getX());
                Vector2D e = new Vector2D(b.getX() + ab.getY(), b.getY() - ab.getX());
                Vector2D f = new Vector2D(a.getX() + ab.getY(), a.getY() - ab.getX());
                if(coordinates.contains(c) && coordinates.contains(d)) {
                    r.add(Stream.of(a, b, c, d).sorted(Comparator.comparing(Vector2D::getX).thenComparing(Vector2D::getY)).toList());
                }
                if(coordinates.contains(e) && coordinates.contains(f)) {
                    r.add(Stream.of(a, b, e, f).sorted(Comparator.comparing(Vector2D::getX).thenComparing(Vector2D::getY)).toList());
                }
            }
        }
        return r;
    }

    private List<List<Vector2D>> findSquares(Vector2D vector) {
        List<List<Vector2D>> l = new ArrayList<>();
        for (int x = 1; x < dimension - vector.getX(); x++) {
            var tl = vector;
            var tr = new Vector2D(tl.getX() +x, tl.getY());
            var br = new Vector2D(tl.getX()+x, tl.getY()+x);
            var bl = new Vector2D(tl.getX(), tl.getY()+x);
            if(treeMap.get(tr) != null && treeMap.get(br) != null && treeMap.get(bl) != null) {
                l.add(List.of(tl, tr, bl, br));
            }
        }
        return l;
    }
}
