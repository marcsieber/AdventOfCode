package year2026.day04;

import common.Utils;

import java.util.*;
import java.util.stream.Collectors;

/**
 * @see <a href="http://adventofcode.com/2026/day/4">Day 04</a>
 */
public class Day04Solution {

//    private static final String inputFile = "2026/provided/day04-example.txt";
    private static final String inputFile = "2026/provided/day04.txt";

    private static final char UNKNOWN = '?';
    private static final boolean DEBUG = false;

    static void main( ) {

        final List<String> input = Utils.readInputFromResources(inputFile);
        final Integer sum1 = input.stream()
                .map(Day04Solution::findShortestPattern)
                .reduce(Integer::sum)
                .get();

        System.out.println(sum1);

    }

    // Utilities
    // ------------------------------------------------------------------------

    private static int findShortestPattern(String s) {
        final List<String> reasonablePermutations = createReasonablePermutations(s);
        final Integer shortest = reasonablePermutations.stream()
                .map(Day04Solution::findPattern)
                .map(String::length)
                .min(Integer::compareTo)
                .get();

        if (DEBUG) {
            final String pat =  reasonablePermutations.stream()
                    .map(Day04Solution::findPattern)
                    .min(Comparator.comparingInt(String::length)).get();
            System.out.println(shortest + ": " + s + " -> " + pat);
        }
        return shortest;
    }

    private static String findPattern(String s) {
        String pattern = s.substring(0, 1);
        outer:
        for (int i = 0; i < s.length(); i++) {
            for (int j = 0; j < pattern.length(); j++) {
                if (i == s.length()) {
                    break outer;
                }
                final char pat = pattern.charAt(j);
                final char current = s.charAt(i++);
                final boolean matches = pat == current;
                if (! matches) {
                    pattern = s.substring(0, pattern.length()+1);
                    i = 0;
                    break;
                }
            }
            i--; // prevent a double increase
        }
        return pattern;
    }

    private static List<Character> findDistinctCharacters(String input) {
        return input.chars()
                .mapToObj(c -> (char) c)
                .distinct()
                .collect(Collectors.toList());
    }

    private static List<String> createReasonablePermutations(String input) {
        final List<Character> availableCharacters = findDistinctCharacters(input);

        if (availableCharacters.size() == 1) {
            final Character first = availableCharacters.getFirst();
            return List.of(String.valueOf(first == UNKNOWN ? 'r' : first));
        }

        if (! availableCharacters.contains(UNKNOWN)) {
            return List.of(input);
        }
        availableCharacters.remove((Character) UNKNOWN);

        final ArrayList<String> result = new ArrayList<>();
        createReasonablePermutations(input, availableCharacters, result);
        return result;
    }

    private static void createReasonablePermutations(String input, List<Character> availableCharacters, List<String> itermediateResult) {
        final int idx = input.indexOf(UNKNOWN);
        if (idx == - 1) {
            itermediateResult.add(input);
            return;
        }

        final char[] array = input.toCharArray();
        for (char c : availableCharacters) {
            array[idx] = c;
            createReasonablePermutations(String.valueOf(array), availableCharacters, itermediateResult);
        }
    }

}
