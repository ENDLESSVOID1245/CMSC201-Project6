
package chapter6;

/**
 * Provides a method for checking whether an integer is prime.
 *
 * @author Dakshitha Peiris
 * @version 1.0
 */
public class PrimeNumberMethod {

    /**
     * Constructs a PrimeNumberMethod object.
     */
    public PrimeNumberMethod() {
    }

    /**
     * Checks whether a number is prime.
     *
     * @param number the integer to check
     * @return true if number is prime, otherwise false
     */
    public static boolean isPrime(int number) {

        if (number < 2) {
            return false;
        }

        for (int divisor = 2; divisor <= number / 2; divisor++) {
            if (number % divisor == 0) {
                return false;
            }
        }

        return true;
    }
}
