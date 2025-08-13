// Lab01Test.java - The JUnit 4 test suite
// This file tests the findMissingNum method in Lab01.java
// It should be placed in src/test/java/

import org.junit.Test;
import static org.junit.Assert.assertEquals;

public class Lab01Test {

    // Instantiate the class to be tested

    @Test
    public void findsMissingNumberInSimpleArray() {
        int[] nums = {3, 0, 1};
        // The expected missing number is 2
        assertEquals("The missing number should be 2", 2, Lab01.findMissingNum(nums));
    }

    @Test
    public void findsMissingNumberInLargerUnsortedArray() {
        int[] nums = {9, 6, 4, 2, 3, 5, 7, 0, 1};
        // The expected missing number is 8
        assertEquals("The missing number should be 8", 8, Lab01.findMissingNum(nums));
    }

    @Test
    public void findsMissingNumberAsZero() {
        int[] nums = {1, 2, 3};
        // The expected missing number is 0
        assertEquals("The missing number should be 0", 0, Lab01.findMissingNum(nums));
    }

    @Test
    public void findsMissingNumberAsLast() {
        int[] nums = {0, 1, 3};
        // The expected missing number is 2
        assertEquals("The missing number should be 2", 2, Lab01.findMissingNum(nums));
    }

    @Test
    public void handlesSingleElementArray() {
        int[] nums = {1};
        // The expected missing number is 0
        assertEquals("The missing number should be 0", 0, Lab01.findMissingNum(nums));
    }
    
    // --- Added test cases ---
    
    @Test
    public void findsMissingNumberInSortedArray() {
        int[] nums = {0, 1, 2, 3, 4, 6};
        // The expected missing number is 5
        assertEquals("The missing number should be 5", 5, Lab01.findMissingNum(nums));
    }
    
    @Test
    public void findsMissingNumberInTwoElementArray() {
        int[] nums = {0, 2};
        // The expected missing number is 1
        assertEquals("The missing number should be 1", 1, Lab01.findMissingNum(nums));
    }

    @Test
    public void findsMissingNumberInLargerDifferentArray() {
        int[] nums = {9, 10, 8, 1, 2, 0, 6, 3, 4, 5};
        // The expected missing number is 7
        assertEquals("The missing number should be 7", 7, Lab01.findMissingNum(nums));
    }
    
    @Test
    public void findsMissingNumberInArrayWithDifferentStart() {
        int[] nums = {1, 3, 0, 2, 5, 6};
        // The expected missing number is 4
        assertEquals("The missing number should be 4", 4, Lab01.findMissingNum(nums));
    }
    
    @Test
    public void handlesEmptyArray() {
        int[] nums = {};
        // The expected missing number is 0
        assertEquals("The missing number should be 0", 0, Lab01.findMissingNum(nums));
    }
}
