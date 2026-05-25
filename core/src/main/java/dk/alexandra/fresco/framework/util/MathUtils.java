package dk.alexandra.fresco.framework.util;

import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class MathUtils {

    private static final BigInteger TWO = BigInteger.valueOf(2);

    private MathUtils() {
    }

    /**
     * Checks whether a value is a quadratic residue, i.e., if it has a square root mod modulus.
     * Uses Euler's criterion (https://en.wikipedia.org/wiki/Euler%27s_criterion).
     *
     * @param value value to test (n)
     * @param modulus prime modulus (p)
     * @return true if value is quadratic residue
     */
    public static boolean isQuadraticResidue(BigInteger value, BigInteger modulus) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Find square root modulo a prime (if the square root exists). Implements Tonelli–Shanks
     * algorithm (https://en.wikipedia.org/wiki/Tonelli%E2%80%93Shanks_algorithm). Variable names
     * correspond to variable names in article.
     *
     * @param value value to find square root of (n)
     * @param modulus prime modulus (p)
     * @return square root (if it exists)
     */
    public static BigInteger modularSqrt(BigInteger value, BigInteger modulus) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Computes the sum of elements with modular wrap-around.
     */
    public static BigInteger sum(List<BigInteger> summands, BigInteger modulus) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Find non-quadratic residue for field.
     *
     * @param modulus modulus of field
     * @return value that is not a quadratic residue
     */
    private static BigInteger getNonQuadraticResidue(BigInteger modulus) {
        BigInteger candidate = TWO;
        while (isQuadraticResidue(candidate, modulus)) {
            candidate = candidate.add(BigInteger.ONE);
        }
        return candidate;
    }

    /**
     * Find values q and s such that input equals q * 2^s and q is odd.
     *
     * @param value input value
     * @return q and s
     */
    private static Pair<BigInteger, Integer> expressAsProductOfPowerOfTwo(BigInteger value) {
        BigInteger q = value;
        int s = 0;
        // keep factoring out 2 until q is not divisible by it anymore
        while (q.mod(TWO).equals(BigInteger.ZERO)) {
            // divide by 2
            q = q.shiftRight(1);
            s++;
        }
        return new Pair<>(q, s);
    }

    /**
     * Turns input value into bits in big-endian order. <p> If the actual bit length of the value is
     * smaller than numBits, the result is padded with 0s. If the bit length is larger only the first
     * numBits bits are used. </p>
     */
    public static List<BigInteger> toBits(BigInteger value, int numBits) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
