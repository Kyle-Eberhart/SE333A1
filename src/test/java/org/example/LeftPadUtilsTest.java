package org.example;


import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class LeftPadUtilsTest {

    // Part 3: Spec-based tests

    @Tag("spec")
    @Test
    void leftPad_strNull_returnsNull() {
        assertNull(LeftPadUtils.leftPad(null, 5, "0"));
    }

    @Tag("spec")
    @Test
    void leftPad_padStrNull_treatedAsSingleSpace() {
        // padStr null => treated as " "
        assertEquals("  a", LeftPadUtils.leftPad("a", 3, null));
    }

    @Tag("spec")
    @Test
    void leftPad_padStrEmpty_treatedAsSingleSpace() {
        // padStr "" => treated as " "
        assertEquals("  a", LeftPadUtils.leftPad("a", 3, ""));
    }

    @Tag("spec")
    @Test
    void leftPad_padsLessOrEqualZero_returnsOriginalString() {
        // pads = size - strLen
        assertEquals("abc", LeftPadUtils.leftPad("abc", 3, "0")); // pads=0
        assertEquals("abc", LeftPadUtils.leftPad("abc", 2, "0")); // pads<0
    }

    @Tag("spec")
    @Test
    void leftPad_padsEqualsPadLen_returnsPadPlusStr() {
        // strLen=1, size=3 => pads=2; padLen=2 => pads == padLen
        assertEquals("00a", LeftPadUtils.leftPad("a", 3, "00"));
    }

    @Tag("spec")
    @Test
    void leftPad_padsLessThanPadLen_returnsSubstringPlusStr() {
        // strLen=1, size=3 => pads=2; padLen=4 => pads < padLen
        assertEquals("WXa", LeftPadUtils.leftPad("a", 3, "WXYZ"));
    }

    @Tag("spec")
    @Test
    void leftPad_padsGreaterThanPadLen_repeatsPadPattern() {
        // strLen=1, size=6 => pads=5; padLen=2 => pads > padLen
        assertEquals("ababaX", LeftPadUtils.leftPad("X", 6, "ab"));
    }
}

