package io.github.ljwlgl.util;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class StringUtilTest {

    @Test
    void subArr2String_ReturnsCorrectSubstring_WhenIndicesAreValid() {
        char[] arr = {'a', 'b', 'c', 'd', 'e'};
        String result = StringUtil.subArr2String(1, 4, arr);
        assertEquals("bcd", result);
    }

    @Test
    void subArr2String_ReturnsNull_WhenEndIndexIsLessThanStartIndex() {
        char[] arr = {'a', 'b', 'c', 'd', 'e'};
        String result = StringUtil.subArr2String(4, 1, arr);
        assertNull(result);
    }

    @Test
    void subArr2String_ReturnsEmptyString_WhenStartAndEndIndicesAreEqual() {
        char[] arr = {'a', 'b', 'c', 'd', 'e'};
        String result = StringUtil.subArr2String(2, 2, arr);
        assertEquals("", result);
    }

    @Test
    void subArr2String_ReturnsFullString_WhenIndicesCoverEntireArray() {
        char[] arr = {'a', 'b', 'c', 'd', 'e'};
        String result = StringUtil.subArr2String(0, 5, arr);
        assertEquals("abcde", result);
    }

    @Test
    void subArr2String_ReturnsCorrectSubstring_WhenArrayContainsSpecialCharacters() {
        char[] arr = {'a', 'b', 'c', '!', '@', '#'};
        String result = StringUtil.subArr2String(2, 5, arr);
        assertEquals("c!@", result);
    }
}
