
package edu.uwm.cs251;

/**
 * An immutable rational number represented in reduced form.
 */
public class Rational implements Comparable<Rational> {

    private final int numerator;
    private final int denominator;

    /** The rational number zero. */
    public static final Rational ZERO = new Rational(0);

    /** The rational number one. */
    public static final Rational ONE = new Rational(1);

    /** The rational number one-half. */
    public static final Rational HALF = new Rational(1, 2);

    /** The rational number two. */
    public static final Rational TWO = new Rational(2);

    /**
     * Creates a rational number from an integer.
     * @param n the integer value
     */
    public Rational(int n) {
        this(n, 1);
    }

    /**
     * Creates a rational number from two integers.
     * @param m the numerator
     * @param n the denominator
     * @exception ArithmeticException if the fraction cannot be represented
     */
    public Rational(int m, int n) {
        this((long) m, (long) n);
    }

    private Rational(long m, long n) {
        if (n == 0) {
            throw new ArithmeticException("Zero denominator");
        }

        long divisor = gcd(m, n);

        m /= divisor;
        n /= divisor;

        if (n < 0) {
            m = -m;
            n = -n;
        }

        if (m < Integer.MIN_VALUE || m > Integer.MAX_VALUE
                || n > Integer.MAX_VALUE) {
            throw new ArithmeticException("Rational number out of range");
        }

        numerator = (int) m;
        denominator = (int) n;
    }

    /**
     * Calculates the greatest common divisor of two numbers.
     * @param a the first number
     * @param b the second number
     * @return the greatest common divisor
     * @exception ArithmeticException if the result cannot be represented
     */
    public static long gcd(long a, long b) {
        while (b != 0) {
            long remainder = a % b;
            a = b;
            b = remainder;
        }

        if (a == Long.MIN_VALUE) {
            throw new ArithmeticException("GCD out of range");
        }

        return Math.abs(a);
    }

    @Override
    public String toString() {
        return numerator + "/" + denominator;
    }

    /**
     * Converts a string into a rational number.
     * @param s the fraction as a string
     * @return the corresponding rational number
     * @exception IllegalArgumentException if there is no slash
     * @exception NumberFormatException if either part is not an integer
     * @exception ArithmeticException if the fraction cannot be represented
     */
    public static Rational fromString(String s) {
        int slash = s.indexOf('/');

        if (slash == -1) {
            throw new IllegalArgumentException("Missing slash");
        }

        int m = Integer.parseInt(s.substring(0, slash));
        int n = Integer.parseInt(s.substring(slash + 1));

        return new Rational(m, n);
    }

    /**
     * Returns the double approximation of this rational number.
     * @return the approximate value
     */
    public double asDouble() {
        return (double) numerator / denominator;
    }

    @Override
    public boolean equals(Object obj) {
        if (!(obj instanceof Rational)) {
            return false;
        }

        Rational other = (Rational) obj;

        return numerator == other.numerator
                && denominator == other.denominator;
    }

    @Override
    public int hashCode() {
        return Double.hashCode(asDouble());
    }

    @Override
    public int compareTo(Rational other) {
        long left = (long) numerator * other.denominator;
        long right = (long) other.numerator * denominator;

        return Long.compare(left, right);
    }

    /**
     * Adds another rational number to this number.
     * @param other the number to add, must not be null
     * @return the sum
     * @exception ArithmeticException if the result cannot be represented
     */
    public Rational add(Rational other) {
        long m = (long) numerator * other.denominator
                + (long) other.numerator * denominator;

        long n = (long) denominator * other.denominator;

        return new Rational(m, n);
    }

    /**
     * Returns the arithmetic negation of this number.
     * @return the negated rational number
     * @exception ArithmeticException if the result cannot be represented
     */
    public Rational neg() {
        return new Rational(-(long) numerator, denominator);
    }

    /**
     * Multiplies this number by another rational number.
     * @param other the multiplier, must not be null
     * @return the product
     * @exception ArithmeticException if the result cannot be represented
     */
    public Rational mul(Rational other) {
        long m = (long) numerator * other.numerator;
        long n = (long) denominator * other.denominator;

        return new Rational(m, n);
    }

    /**
     * Returns the multiplicative inverse of this number.
     * @return the reciprocal
     * @exception ArithmeticException if the inverse cannot be represented
     */
    public Rational inv() {
        return new Rational((long) denominator, numerator);
    }
}
