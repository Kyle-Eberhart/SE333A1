package org.example;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;


class NumberUtilsTest { // Kyle Eberhart, Online - asynch.

/*
    Partitions:
    2a) Individual Input Partitions (left or right)
    - Null list
    - Empty list (represents 0)
    - Valid digit list (all digits in [0..9])
    - Invalid digit list (digit < 0 or > 9)

    2b) Combination Input Partitions (left + right)
    - One or both inputs null
    - Both inputs empty
    - One empty, one non-empty
    - Same length inputs
    - Different length inputs
    - No carry
    - Single carry
    - Carry chain across digits
    - Invalid digit in either input

    Output Partitions
    - Null output
    - Zero output ([0])
    - Normal sum (no new most-significant digit)
    - Sum with new most-significant digit
    - Leading zeros removed
    - Exception output (IllegalArgumentException)

*/


    // Helper method to create mutable lists
    private List<Integer> list(Integer... digits) {
        return new ArrayList<>(Arrays.asList(digits));
    }

    // Example: null + [1,2,3]
    @Test
    @Tag("Spec")
    void add_leftIsNull_returnsNull() {
        // Arrange
        List<Integer> left = null;
        List<Integer> right = list(1, 2, 3);

        // Act
        List<Integer> result = NumberUtils.add(left, right);

        // Assert
        assertNull(result);
    }

    // Example: [] + []
    @Test
    @Tag("Spec")
    void add_bothEmpty_returnsZero() {
        // Arrange
        List<Integer> left = new ArrayList<>();
        List<Integer> right = new ArrayList<>();

        // Act
        List<Integer> result = NumberUtils.add(left, right);

        // Assert
        assertEquals(list(0), result);
    }

    // Example: [] + [4,2]
    @Test
    @Tag("Spec")
    void add_leftEmpty_rightNonEmpty_returnsRight() {
        // Arrange
        List<Integer> left = new ArrayList<>();
        List<Integer> right = list(4, 2);

        // Act
        List<Integer> result = NumberUtils.add(left, right);

        // Assert
        assertEquals(list(4, 2), result);
    }

    // Example: [2,3] + [4,2]
    @Test
    @Tag("Spec")
    void add_sameLength_noCarry_returnsCorrectSum() {
        // Arrange
        List<Integer> left = list(2, 3);
        List<Integer> right = list(4, 2);

        // Act
        List<Integer> result = NumberUtils.add(left, right);

        // Assert
        assertEquals(list(6, 5), result);
    }

    // Example: [1,2,3] + [4,5]
    @Test
    @Tag("Spec")
    void add_differentLengths_noCarry_returnsCorrectSum() {
        // Arrange
        List<Integer> left = list(1, 2, 3);
        List<Integer> right = list(4, 5);

        // Act
        List<Integer> result = NumberUtils.add(left, right);

        // Assert
        assertEquals(list(1, 6, 8), result);
    }

    // Example: [9] + [1]
    @Test
    @Tag("Spec")
    void add_singleCarry_createsNewDigit() {
        // Arrange
        List<Integer> left = list(9);
        List<Integer> right = list(1);

        // Act
        List<Integer> result = NumberUtils.add(left, right);

        // Assert
        assertEquals(list(1, 0), result);
    }

    // Example: [9,9,9] + [1]
    @Test
    @Tag("Spec")
    void add_carryChain_createsNewDigit() {
        // Arrange
        List<Integer> left = list(9, 9, 9);
        List<Integer> right = list(1);

        // Act
        List<Integer> result = NumberUtils.add(left, right);

        // Assert
        assertEquals(list(1, 0, 0, 0), result);
    }

    // Example: [0,0,1] + [0]
    @Test
    @Tag("Spec")
    void add_removesLeadingZeros() {
        // Arrange
        List<Integer> left = list(0, 0, 1);
        List<Integer> right = list(0);

        // Act
        List<Integer> result = NumberUtils.add(left, right);

        // Assert
        assertEquals(list(1), result);
    }

    // Example: [1,-1,3] + [2,3]
    @Tag("Spec")
    @Test
    void add_invalidDigitBelowZero_throwsException() {
        // Arrange
        List<Integer> left = list(1, -1, 3);
        List<Integer> right = list(2, 3);

        // Act + Assert
        assertThrows(IllegalArgumentException.class,
                () -> NumberUtils.add(left, right));
    }

    // Example: [1,2] + [10]
    @Tag("spec")
    @Test
    void add_invalidDigitAboveNine_throwsException() {
        // Arrange
        List<Integer> left = list(1, 2);
        List<Integer> right = list(10);

        // Act + Assert
        assertThrows(IllegalArgumentException.class,
                () -> NumberUtils.add(left, right));
    }



    // A2
    @Tag("structural")
    @Test
    void add_rightNull_returnsNull() {
        List<Integer> left = list(1);
        List<Integer> result = NumberUtils.add(left, null);
        assertNull(result);
    }

    @Tag("structural")
    @Test
    void add_leftDigitNegative_throws() {
        assertThrows(IllegalArgumentException.class,
                () -> NumberUtils.add(list(-1), list(0)));
    }

    @Tag("structural")
    @Test
    void add_rightDigitGreaterThan9_throws() {
        assertThrows(IllegalArgumentException.class,
                () -> NumberUtils.add(list(0), list(10)));
    }

    @Tag("structural")
    @Test
    void add_rightDigitNegative_throws() {
        assertThrows(IllegalArgumentException.class,
                () -> NumberUtils.add(list(0), list(-1)));
    }

    @Tag("structural")
    @Test
    void add_leftDigitGreaterThan9_throws() {
        assertThrows(IllegalArgumentException.class,
                () -> NumberUtils.add(list(10), list(0)));
    }









}
