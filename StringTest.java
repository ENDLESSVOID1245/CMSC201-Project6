
/*
 * Class: CMSC 201
 * Project: Project 6
 * Instructor: Gregory Grinberg
 * Student: Dakshitha Peiris
 * Date: December 14, 2026
 * Description: JUnit 4 tests for Java String methods.
 */

package chapter6;

import static org.junit.Assert.assertEquals;

import org.junit.Test;

/**
 * Tests selected methods of the Java String class.
 *
 * @author Dakshitha Peiris
 * @version 1.0
 */
public class StringTest {

    /**
     * Constructs a StringTest object.
     */
    public StringTest() {
    }

    /**
     * Tests the length method.
     */
    @Test
    public void testLength() {
        String text = "Introduction to Java";
        assertEquals(20, text.length());
    }

    /**
     * Tests the charAt method.
     */
    @Test
    public void testCharAt() {
        String text = "Java";
        assertEquals('J', text.charAt(0));
        assertEquals('a', text.charAt(3));
    }

    /**
     * Tests the substring method.
     */
    @Test
    public void testSubstring() {
        String text = "Introduction";
        assertEquals("Intro", text.substring(0, 5));
        assertEquals("duction", text.substring(5));
    }

    /**
     * Tests the indexOf method.
     */
    @Test
    public void testIndexOf() {
        String text = "Introduction to Java";
        assertEquals(0, text.indexOf("Intro"));
        assertEquals(16, text.indexOf("Java"));
        assertEquals(-1, text.indexOf("Python"));
    }
}
