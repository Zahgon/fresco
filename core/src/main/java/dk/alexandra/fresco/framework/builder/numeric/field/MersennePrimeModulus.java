package dk.alexandra.fresco.framework.builder.numeric.field;

import java.io.Serializable;
import java.math.BigInteger;

/**
 * An implementation of modulus assuming the prime is a psuedo Mersenne prime.
 */
final class MersennePrimeModulus implements Serializable {

    private static final long serialVersionUID = 7869304549721103721L;

    private final int bitLength;

    private final BigInteger constant;

    private final BigInteger precomputedBitMask;

    private final BigInteger prime;

    // Precomputed values used for modular inverse
    private static final int[] a = { 1, 2, 3, 6, 12, 15, 30, 60, 120, 240, 255 };

    private int b0, j0, d0;

    /**
     * Creates a modulus assuming a psuedo Mersenne prime in the form:
     * <code>2<sup>bitLength</sup>-constant</code>. Users must choose constant adequately for
     * the modulus to actually be a prime.
     *
     * @param bitLength the bitlength of the psuedo Mersenne
     * @param constant  the (small) constant
     */
    MersennePrimeModulus(int bitLength, int constant) {
        if (bitLength <= 0) {
            throw new IllegalArgumentException("Negative bit length");
        }
        if (constant <= 0) {
            throw new IllegalArgumentException("Negative constant");
        }
        this.bitLength = bitLength;
        this.constant = BigInteger.valueOf(constant);
        BigInteger shifted = BigInteger.ONE.shiftLeft(bitLength);
        this.precomputedBitMask = shifted.subtract(BigInteger.ONE);
        this.prime = shifted.subtract(BigInteger.valueOf(constant));
        if (prime.compareTo(BigInteger.ZERO) <= 0) {
            throw new IllegalArgumentException("Constant is too large, the prime is now less than or equal to zero");
        }
        initInverse();
    }

    /**
     * Gets the prime used for modulus as a BigInteger.
     *
     * @return the BigInteger equivalent
     */
    BigInteger getPrime() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Takes the value and computes the equivalent value in
     * <i>0, ..., p - 1</i> for modulus <i>p</i>. This is used to sanitize the values after each
     * operation that could bring the value outside these bounds.
     *
     * @param value the value to make sure is in the correct interval.
     * @return <code>value mod this</code>
     */
    BigInteger ensureInField(BigInteger value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Precompute some values used in the modular inverse which are independent of the input
     */
    private void initInverse() {
        this.b0 = 0;
        int w0 = 1;
        int c = constant.intValue();
        while (w0 < c + 2) {
            w0 = 2 * w0;
            b0 = b0 + 1;
        }
        this.j0 = w0 - c - 2;
        this.d0 = 10;
        while (a[d0] > j0) {
            d0 = d0 - 1;
        }
        j0 = j0 - a[d0];
    }

    /**
     * Compute the inverse modulo this modulus
     */
    BigInteger inverse(BigInteger value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
