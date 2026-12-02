package year2026.day02;

import common.Utils;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * @see <a href="http://adventofcode.com/2026/day/2">Day 02</a>
 */
public class Day02Solution {

    //private static final String inputFile = "2026/provided/day02-example.txt";
    private static final String inputFile = "2026/provided/day02.txt";

    static void main() {

        final List<String> input = Utils.readInputFromResources(inputFile);

        final StepTracker stepTracker = new StepTracker();
        final int steps = stepTracker.countSteps(input.getFirst());
        System.out.printf("steps: %s\n", steps);

        final int optimizedSteps = stepTracker.countOptimizedSteps(input.getFirst());
        System.out.printf("optimized steps: %s\n", optimizedSteps);
    }
    
    // Utilities
    // ------------------------------------------------------------------------

    private static class StepTracker {

        private static final char[] waypointOrder = new char [] {
                'r', 'o', 'y', 'g', 'b', 'v'
        };

        private int countSteps(String program) {
            int idx = 0;
            int steps = 0;
            for (Character c : program.toCharArray()) {
                boolean initial = true;
                while (c != waypointOrder[idx] || initial) {
                    initial = false;
                    steps ++;
                    idx = idx + 1 < waypointOrder.length ? idx + 1 : 0;
                }
            }
            return steps;
        }

        private int countOptimizedSteps(String program) {
            final Map<Character, Long> letterCount = Arrays.stream(program.split(""))
                    .map( c -> c.charAt(0))
                    .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));

            final StringBuilder sb = new StringBuilder(); // now build a more efficient program
            for (char w : new char [] {'r', 'v', 'b', 'g', 'y', 'o'}) {
                sb.repeat(Character.toString(w), (int) (long) letterCount.getOrDefault(w, 0L));
            }

            return countSteps(sb.toString());
        }
    }

}
