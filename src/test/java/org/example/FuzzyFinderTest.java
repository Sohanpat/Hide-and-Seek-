package org.example;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.ArrayList;
import static org.junit.jupiter.api.Assertions.*;

public class FuzzyFinderTest {

  private FuzzyListGenerator generator;
  private FuzzyFinder finder;
  private ArrayList<Fuzzy> sortedFuzzies;
  private ArrayList<Fuzzy> randomFuzzies;

  @BeforeEach
  void setUp() {
    generator = new FuzzyListGenerator();
    finder = new FuzzyFinder();
    sortedFuzzies = generator.sortedRainbowFuzzies();
    randomFuzzies = generator.randomizedRainbowFuzzies();
  }

  @Test
  void testLinearSearchSorted() {
    int index = finder.linearSearch(sortedFuzzies);
    System.out.println("Test 1 - Linear Search (Sorted): index = " + index);
    assertNotEquals(-1, index);
    assertEquals("gold", sortedFuzzies.get(index).color);
  }

  @Test
  void testBinarySearchSorted() {
    int index = finder.binarySearch(sortedFuzzies);
    System.out.println("Test 2 - Binary Search (Sorted): index = " + index);
    assertNotEquals(-1, index);
    assertEquals("gold", sortedFuzzies.get(index).color);
  }

  @Test
  void testLinearSearchRandom() {
    int index = finder.linearSearch(randomFuzzies);
    System.out.println("Test 3 - Linear Search (Random): index = " + index);
    assertNotEquals(-1, index);
    assertEquals("gold", randomFuzzies.get(index).color);
  }

  @Test
  void testBinarySearchRandom() {
    int index = finder.binarySearch(randomFuzzies);
    System.out.println("Test 4 - Binary Search (Random): index = " + index);
    System.out.println("Binary search on unsorted list returned: " + index);
  }
}
