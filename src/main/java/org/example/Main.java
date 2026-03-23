package org.example;

import java.util.ArrayList;

public class Main {
  public static void main(String[] args) {
    FuzzyListGenerator generator = new FuzzyListGenerator();
    FuzzyFinder finder = new FuzzyFinder();

    ArrayList<Fuzzy> sortedFuzzies = generator.sortedRainbowFuzzies();
    ArrayList<Fuzzy> randomFuzzies = generator.randomizedRainbowFuzzies();

    int testOne   = finder.linearSearch(sortedFuzzies);
    int testTwo   = finder.binarySearch(sortedFuzzies);
    int testThree = finder.linearSearch(randomFuzzies);
    int testFour  = finder.binarySearch(randomFuzzies);

    System.out.println("Test 1 - Linear Search (Sorted): index = " + testOne);
    System.out.println("Test 2 - Binary Search (Sorted): index = " + testTwo);
    System.out.println("Test 3 - Linear Search (Random): index = " + testThree);
    System.out.println("Test 4 - Binary Search (Random): index = " + testFour);
  }
}
