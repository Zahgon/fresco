package dk.alexandra.fresco.framework.builder.numeric.field;

import dk.alexandra.fresco.framework.util.MathUtils;
import java.math.BigInteger;

/**
 * An element in a field defined by a {@link BigIntegerModulus}.
 */
final class BigIntegerFieldElement implements FieldElement {

    private static final long serialVersionUID = -6786266947587799652L;

    private final BigInteger value;

    private final BigIntegerModulus modulus;

    private BigIntegerFieldElement(BigInteger value, BigIntegerModulus modulus) {
        this.value = modulus.reduceModThis(value);
        this.modulus = modulus;
    }

    private FieldElement create(BigInteger value) {
        return create(value, this.modulus);
    }

    static FieldElement create(BigInteger value, BigIntegerModulus modulus) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static FieldElement create(long value, BigIntegerModulus modulus) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static FieldElement create(String string, BigIntegerModulus modulus) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public FieldElement add(FieldElement operand) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public FieldElement subtract(FieldElement operand) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public FieldElement negate() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public FieldElement multiply(FieldElement operand) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public FieldElement sqrt() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public FieldElement modInverse() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isZero() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public BigInteger toBigInteger() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private BigInteger getModulus() {
        return modulus.getBigInteger();
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
