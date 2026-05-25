package dk.alexandra.fresco.suite.spdz2k.datatypes;

import dk.alexandra.fresco.framework.builder.numeric.field.FieldElement;
import dk.alexandra.fresco.framework.network.serializers.ByteSerializer;
import dk.alexandra.fresco.framework.util.StrictBitVector;
import dk.alexandra.fresco.suite.spdz2k.util.UIntSerializer;
import java.math.BigInteger;
import java.security.SecureRandom;

public class CompUInt128Factory implements CompUIntFactory<CompUInt128> {

    private static final CompUInt128 ZERO = new CompUInt128(new byte[16]);

    private static final BigInteger valueModulus = BigInteger.ONE.shiftLeft(64);

    private static final BigInteger valueHalfModulus = BigInteger.ONE.shiftLeft(32);

    private final SecureRandom random;

    private final ByteSerializer<CompUInt128> serializer;

    public CompUInt128Factory() {
        random = new SecureRandom();
        serializer = new UIntSerializer<>(this);
    }

    @Override
    public CompUInt128 deserialize(byte[] bytes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public CompUInt128 createRandom() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ByteSerializer<CompUInt128> getSerializer() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int getLowBitLength() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int getHighBitLength() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public CompUInt128 createElement(BigInteger value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public CompUInt128 createElement(long value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public BigInteger getModulus() {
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
    public CompUInt128 zero() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
