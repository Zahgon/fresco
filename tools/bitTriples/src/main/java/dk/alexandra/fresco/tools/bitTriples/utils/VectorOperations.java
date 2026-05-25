package dk.alexandra.fresco.tools.bitTriples.utils;

import dk.alexandra.fresco.framework.network.Network;
import dk.alexandra.fresco.framework.util.ExceptionConverter;
import dk.alexandra.fresco.framework.util.StrictBitVector;
import dk.alexandra.fresco.tools.bitTriples.BitTripleResourcePool;
import dk.alexandra.fresco.tools.bitTriples.prg.BytePrg;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.stream.Collectors;

public final class VectorOperations {

    private VectorOperations() {
        throw new RuntimeException("Instantiation of VectorOperations is not allowed.");
    }

    /**
     * Checks whether the vector is zero.
     */
    public static boolean isZero(StrictBitVector vector) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static StrictBitVector multiply(StrictBitVector vector, boolean bit) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static List<StrictBitVector> multiply(List<StrictBitVector> list, StrictBitVector r) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static StrictBitVector sum(List<StrictBitVector> toSum) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static StrictBitVector xor(StrictBitVector a, StrictBitVector b) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean sum(StrictBitVector toSum) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static StrictBitVector xorAtIndex(List<List<StrictBitVector>> toSum, int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static StrictBitVector and(StrictBitVector a, StrictBitVector b) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Takes a List of Lists of vectors, and sum the vectors at matching indices.
     * @param vectors matrix of vectors
     * @param length the length of the inner lists
     * @return list of the sums
     */
    public static List<StrictBitVector> sumMatchingIndices(List<List<StrictBitVector>> vectors, int length) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Sends vector to others and receives others' vector.
     *
     * @param vector own vector
     */
    public static StrictBitVector openVector(StrictBitVector vector, BitTripleResourcePool resourcePool, Network network) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static List<StrictBitVector> mapToList(Map<Integer, StrictBitVector> map) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Generates a random StrictBitVector with exactly c 1's, and the rest 0's.
     *
     * @param c number of 1's.
     * @param size size of .
     * @return A vector with c bits set.
     */
    public static StrictBitVector generateRandomIndices(int c, int size, BitTripleResourcePool resourcePool, BytePrg jointSampler) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Sets c bits in the given vector that was previously not set.
     *
     * @param vector vector
     * @param random random
     * @param c number of bits to be set
     * @return The vector with c new bits set.
     */
    public static StrictBitVector setBits(StrictBitVector vector, Random random, int c) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
