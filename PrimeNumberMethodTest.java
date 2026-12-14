/*
 * Class: CMSC 201
 * Project: Project 6
 * Instructor: Gregory Grinberg
 * Student: Dakshitha Peiris
 * Date: December 14, 2026
 * Description: JUnit 4 tests for the required Java methods.
 */
package chapter6;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

/**
 * Tests the isPrime method in PrimeNumberMethod.
 *
 * @author Dakshitha Peiris 
 * @version 1.0
 */
public class PrimeNumberMethodTest {
	
    /**
     * Constructs a PrimeNumberMethodTest object.
     */
    public PrimeNumberMethodTest() {
    }
	
	

    /**
     * Tests values that should be prime.
     */
    @Test
    public void testPrimeNumbers() {
        assertTrue(PrimeNumberMethod.isPrime(2));
        assertTrue(PrimeNumberMethod.isPrime(3));
        assertTrue(PrimeNumberMethod.isPrime(5));
        assertTrue(PrimeNumberMethod.isPrime(17));
        assertTrue(PrimeNumberMethod.isPrime(97));
    }

    /**
     * Tests values that should not be prime.
     */
    @Test
    public void testNonPrimeNumbers() {
        assertFalse(PrimeNumberMethod.isPrime(4));
        assertFalse(PrimeNumberMethod.isPrime(9));
        assertFalse(PrimeNumberMethod.isPrime(25));
        assertFalse(PrimeNumberMethod.isPrime(100));
    }

    /**
     * Tests numbers below the first prime number.
     */
    @Test
    public void testNumbersLessThanTwo() {
        assertFalse(PrimeNumberMethod.isPrime(1));
        assertFalse(PrimeNumberMethod.isPrime(0));
        assertFalse(PrimeNumberMethod.isPrime(-5));
    }
}
