package dk.alexandra.fresco.framework.builder.numeric.field;

import dk.alexandra.fresco.framework.util.StrictBitVector;
import java.math.BigInteger;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * A finite field where the modulus is known to be pseudo Mersenne prime. This class enables the use
 * of tailored mod computation utilising the knowledge about the modulus structure.
 */
public final class MersennePrimeFieldDefinition implements FieldDefinition {

    /**
     * Default field definition for a few bit lengths.
     */
    private static final Map<Integer, Integer> precomputed = createPrecomputedModuli();

    private final MersennePrimeModulus modulus;

    private final BigInteger modulusHalf;

    private final int modulusBitLength;

    private final FieldUtils utils;

    /**
     * Construct a new field definition for a pseudo Mersenne prime.
     *
     * @param bitLength the bitlength of the prime
     * @param constant  the constant subtracted from 2^bitLength
     */
    MersennePrimeFieldDefinition(int bitLength, int constant) {
        this.modulus = new MersennePrimeModulus(bitLength, constant);
        this.modulusHalf = modulus.getPrime().shiftRight(1);
        this.modulusBitLength = bitLength;
        this.utils = new FieldUtils(modulusBitLength, this::createElement);
    }

    /**
     * Try to find a pseudo-Mersenne prime with the given bit length.
     */
    public static MersennePrimeFieldDefinition find(int bitlength) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public FieldElement createElement(long value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public FieldElement createElement(String value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public FieldElement createElement(BigInteger value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public BigInteger getModulus() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int getBitLength() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public StrictBitVector convertToBitVector(FieldElement fieldElement) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public BigInteger convertToUnsigned(FieldElement value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public BigInteger convertToSigned(BigInteger asUnsigned) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public byte[] serialize(FieldElement fieldElement) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public byte[] serialize(List<FieldElement> fieldElements) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public FieldElement deserialize(byte[] bytes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<FieldElement> deserializeList(byte[] bytes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static Map<Integer, Integer> createPrecomputedModuli() {
        return new HashMap<Integer, Integer>() {

            {
                put(512, 569);
                put(384, 317);
                put(256, 587);
                put(128, 173);
                put(64, 59);
                put(32, 5);
                put(16, 17);
                put(8, 5);
            }
        };
    }
}
