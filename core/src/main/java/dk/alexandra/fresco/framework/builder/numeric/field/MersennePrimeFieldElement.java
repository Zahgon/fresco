package dk.alexandra.fresco.framework.builder.numeric.field;

import dk.alexandra.fresco.framework.util.MathUtils;
import java.math.BigInteger;

final class MersennePrimeFieldElement implements FieldElement {

    private final BigInteger value;

    private final MersennePrimeModulus modulus;

    private MersennePrimeFieldElement(BigInteger value, MersennePrimeModulus modulus) {
        if (value.signum() < 0) {
            BigInteger positiveValue = modulus.ensureInField(value.abs());
            this.value = modulus.getPrime().subtract(positiveValue);
        } else {
            this.value = modulus.ensureInField(value);
        }
        this.modulus = modulus;
    }

    private FieldElement create(BigInteger value) {
        return new MersennePrimeFieldElement(value, modulus);
    }

    static FieldElement create(BigInteger value, MersennePrimeModulus modulus) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static FieldElement create(long value, MersennePrimeModulus modulus) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static FieldElement create(String string, MersennePrimeModulus modulus) {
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
        return modulus.getPrime();
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
