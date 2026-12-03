package year2026.day03;

import common.Utils;

import java.awt.*;
import java.util.List;

/**
 * @see <a href="http://adventofcode.com/2026/day/3">Day 03</a>
 */
public class Day03Solution {

    //private static final String inputFile = "2026/provided/day03-example.txt";
    private static final String inputFile = "2026/provided/day03.txt";

    public static final char TREE = '#';
    public static final char GROUND = '.';

    static void main() {
        final List<String> input = Utils.readInputFromResources(inputFile);
        final char [][] forest = Utils.as2dArray(input);

        System.out.println(countSquares(forest));
    }

    private static int countSquares(char[][] forest) {
        int squares = 0;
        for (int y = 0; y < forest.length; y ++) {
            for (int x = 0; x < forest[y].length; x ++) {
                for (int length = 1; length <= Math.min(forest.length - y -1, forest[y].length - x -1); length++){
                    squares += isSquare(new Point(x, y), length, forest) ? 1 : 0;
                }
            }
        }
        return squares;
    }

    private static boolean isSquare(Point p, int size, char [][] forest) {
        for (Point pt : edgesFor(p, size)) {
            if (forest[pt.y][pt.x] != TREE) { return false; }
        }
        return true;
    }
    
    // Utilities
    // ------------------------------------------------------------------------

    private static List<Point> edgesFor(Point p, int length) {
        return List.of(
                new Point(p.x, p.y),
                new Point(p.x + length, p.y ),
                new Point(p.x, p.y + length),
                new Point(p.x + length, p.y + length )
        );
    }

}
