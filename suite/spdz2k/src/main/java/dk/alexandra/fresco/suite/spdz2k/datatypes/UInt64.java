package dk.alexandra.fresco.suite.spdz2k.datatypes;

import dk.alexandra.fresco.framework.util.ByteAndBitConverter;
import java.math.BigInteger;

/**
 * A wrapper for the long type adhering to the {@link UInt} interface so that it can be used by
 * {@link CompUInt} instances.
 */
public class UInt64 implements UInt<UInt64> {

    private final long value;

    public UInt64(long value) {
        this.value = value;
    }

    @Override
    public UInt64 add(UInt64 other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public UInt64 multiply(UInt64 other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public UInt64 subtract(UInt64 other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public UInt64 negateUInt() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isZero() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int getBitLength() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public byte[] toByteArray() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public BigInteger toBigInteger() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public long toLong() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int toInt() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
