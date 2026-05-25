package dk.alexandra.fresco.framework.builder.numeric.field;

import dk.alexandra.fresco.framework.util.StrictBitVector;
import java.math.BigInteger;
import java.util.List;

/**
 * Defines a field based on a {@link BigIntegerModulus}
 */
public final class BigIntegerFieldDefinition implements FieldDefinition {

    private final BigIntegerModulus modulus;

    private final BigInteger modulusHalf;

    private final FieldUtils utils;

    private final int modulusBitLength;

    /**
     * Construct a new field definition for a specified modulus.
     *
     * @param modulus the modulus
     */
    public BigIntegerFieldDefinition(BigInteger modulus) {
        this.modulus = new BigIntegerModulus(modulus);
        this.modulusHalf = this.modulus.getBigInteger().shiftRight(1);
        this.modulusBitLength = this.modulus.getBigInteger().bitLength();
        this.utils = new FieldUtils(modulusBitLength, this::createElement);
    }

    /**
     * Construct a new field definition for a specified modulus.
     *
     * @param modulus the modulus as a string.
     */
    public BigIntegerFieldDefinition(String modulus) {
        this(new BigInteger(modulus));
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
}
