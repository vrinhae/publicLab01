// Lab01Test.java - The JUnit 5 test suite
// This file tests the findMissingNum method in Lab01.java
// It should be placed in src/test/java/

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.assertEquals;

class Lab01Test {

    // Instantiate the class to be tested
    private final Lab01 lab = new Lab01();

    @Test
    @DisplayName("Test case 1: Finds the missing number in a simple array")
    void findsMissingNumberInSimpleArray() {
        int[] nums = {3, 0, 1};
        // The expected missing number is 2
        assertEquals(2, lab.findMissingNum(nums), "The missing number should be 2");
    }

    @Test
    @DisplayName("Test case 2: Finds the missing number in a larger, unsorted array")
    void findsMissingNumberInLargerUnsortedArray() {
        int[] nums = {9, 6, 4, 2, 3, 5, 7, 0, 1};
        // The expected missing number is 8
        assertEquals(8, lab.findMissingNum(nums), "The missing number should be 8");
    }

    @Test
    @DisplayName("Test case 3: Finds the missing number when it is the first number (0)")
    void findsMissingNumberAsZero() {
        int[] nums = {1, 2, 3};
        // The expected missing number is 0
        assertEquals(0, lab.findMissingNum(nums), "The missing number should be 0");
    }

    @Test
    @DisplayName("Test case 4: Finds the missing number when it is the last number")
    void findsMissingNumberAsLast() {
        int[] nums = {0, 1, 3};
        // The expected missing number is 2
        assertEquals(2, lab.findMissingNum(nums), "The missing number should be 2");
    }

    @Test
    @DisplayName("Test case 5: Handles a single-element array")
    void handlesSingleElementArray() {
        int[] nums = {1};
        // The expected missing number is 0
        assertEquals(0, lab.findMissingNum(nums), "The missing number should be 0");
    }
    
    // --- Added test cases ---
    
    @Test
    @DisplayName("Test case 6: Finds the missing number in a sorted array")
    void findsMissingNumberInSortedArray() {
        int[] nums = {0, 1, 2, 3, 4, 6};
        // The expected missing number is 5
        assertEquals(5, lab.findMissingNum(nums), "The missing number should be 5");
    }
    
    @Test
    @DisplayName("Test case 7: Finds the missing number in an array with only two elements")
    void findsMissingNumberInTwoElementArray() {
        int[] nums = {0, 2};
        // The expected missing number is 1
        assertEquals(1, lab.findMissingNum(nums), "The missing number should be 1");
    }

    @Test
    @DisplayName("Test case 8: Finds the missing number in a larger, different array")
    void findsMissingNumberInLargerDifferentArray() {
        int[] nums = {11, 10, 8, 12, 9};
        // The expected missing number is 7
        assertEquals(7, lab.findMissingNum(nums), "The missing number should be 7");
    }
    
    @Test
    @DisplayName("Test case 9: Finds the missing number when array starts from a non-zero value")
    void findsMissingNumberInArrayWithDifferentStart() {
        int[] nums = {1, 3, 2, 5, 6};
        // The expected missing number is 4
        assertEquals(4, lab.findMissingNum(nums), "The missing number should be 4");
    }
    
    @Test
    @DisplayName("Test case 10: Handles an empty array (assuming the missing number is 0)")
    void handlesEmptyArray() {
        int[] nums = {};
        // The expected missing number is 0
        assertEquals(0, lab.findMissingNum(nums), "The missing number should be 0");
    }
}
