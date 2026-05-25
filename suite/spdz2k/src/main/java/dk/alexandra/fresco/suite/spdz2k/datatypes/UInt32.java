package dk.alexandra.fresco.suite.spdz2k.datatypes;

import dk.alexandra.fresco.framework.util.ByteAndBitConverter;
import java.math.BigInteger;

/**
 * A wrapper for the int type adhering to the {@link UInt} interface so that it can be used by
 * {@link CompUInt} instances.
 */
public class UInt32 implements UInt<UInt32> {

    private final int value;

    public UInt32(int value) {
        this.value = value;
    }

    @Override
    public UInt32 add(UInt32 other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public UInt32 multiply(UInt32 other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public UInt32 subtract(UInt32 other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public UInt32 negateUInt() {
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
