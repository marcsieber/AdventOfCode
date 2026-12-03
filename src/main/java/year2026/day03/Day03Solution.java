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

    static void main() {
        final List<String> input = Utils.readInputFromResources(inputFile);
        final char [][] forest = Utils.as2dArray(input);
        System.out.println(countSquaresRotated(forest, false));
        System.out.println(countSquaresRotated(forest, true));
    }

    private static int countSquaresRotated(char[][] forest, boolean rotate) {
        int squares = 0;
        for (int y = 0; y < forest.length; y ++) {
            for (int x = 0; x < forest[y].length; x ++) {
                /* through rotation the length might be bigger than width -p.x */
                for (int length = 1; length <= forest.length; length++) {
                    for (int rotY = 0; ( ! rotate && rotY == 0) || (rotate && rotY <= forest.length); rotY++) {
                        final List<Point> edges = edgesFor(new Point(x, y), new Point(length, rotY));
                        if (isWithinBounds(edges, forest)) {
                            if (isSquare(edges, forest)) {
                                squares++;
                            }
                        }
                    }
                }
            }
        }
        return squares;
    }

    private static boolean isSquare(List<Point> edges, char [][] forest) {
        for (Point pt : edges) {
            if (forest[pt.y][pt.x] != TREE) { return false; }
        }
        return true;
    }
    
    // Utilities
    // ------------------------------------------------------------------------

    private static List<Point> edgesFor(Point p1, Point relativeDirVec) {
        final Point p2 = new Point(p1.x + relativeDirVec.x, p1.y + relativeDirVec.y);
        final Point p3 = new Point(p2.x - relativeDirVec.y, p2.y + relativeDirVec.x);
        final Point p4 = new Point(p3.x - relativeDirVec.x, p3.y - relativeDirVec.y);

        return List.of(p1,p2,p3,p4);
    }

    private static boolean isWithinBounds(List<Point> points, char[][] forest) {
        for (Point p : points) {
            if ( ! isWithinBounds(p, forest)) {
                return false;
            }
        }
        return true;
    }
    private static boolean isWithinBounds(Point p, char[][] forest) {
        return 0 <= p.x && 0 <= p.y && p.y < forest.length  && p.x < forest[0].length;
    }
}
