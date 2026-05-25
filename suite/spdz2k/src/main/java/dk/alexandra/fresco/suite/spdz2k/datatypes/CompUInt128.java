package dk.alexandra.fresco.suite.spdz2k.datatypes;

import dk.alexandra.fresco.framework.builder.numeric.field.FieldElement;
import java.math.BigInteger;

/**
 * Unsigned 128-bit integer with support for in-place operations. <p>Loosely follows this article
 * https://locklessinc.com/articles/256bit_arithmetic/. Note that this class is NOT SAFE to
 * instantiate with negative values.</p>
 */
public class CompUInt128 implements CompUInt<UInt64, UInt64, CompUInt128> {

    private static final CompUInt128 ONE = new CompUInt128(1);

    private final long high;

    private final int mid;

    private final int low;

    /**
     * Creates new {@link CompUInt128}. <p>Do <b>not</b> pad bytes by default.</p>
     *
     * @param bytes bytes interpreted in big-endian order.
     */
    public CompUInt128(byte[] bytes) {
        this(bytes, false);
    }

    /**
     * Creates new {@link CompUInt128}.
     *
     * @param bytes bytes interpreted in big-endian order.
     * @param requiresPadding indicates if the bytes need to be padded up to 16 bytes.
     */
    public CompUInt128(byte[] bytes, boolean requiresPadding) {
        byte[] padded = requiresPadding ? CompUInt.pad(bytes, 128) : bytes;
        if (padded.length == 8) {
            // we are instantiating from the least significant bits only
            this.high = 0L;
            this.mid = toInt(padded, 4);
            this.low = toInt(padded, 0);
        } else {
            this.high = toLong(padded, 8);
            this.mid = toInt(padded, 4);
            this.low = toInt(padded, 0);
        }
    }

    /**
     * Creates new {@link CompUInt128} from {@link BigInteger}.
     */
    public CompUInt128(BigInteger value) {
        this(value.toByteArray(), true);
    }

    CompUInt128(long high, int mid, int low) {
        this.high = high;
        this.mid = mid;
        this.low = low;
    }

    CompUInt128(UInt64 value) {
        this(value.toLong());
    }

    CompUInt128(long value) {
        this.high = 0;
        this.mid = (int) (value >>> 32);
        this.low = (int) value;
    }

    CompUInt128(CompUInt128 other) {
        this.high = other.high;
        this.mid = other.mid;
        this.low = other.low;
    }

    @Override
    public CompUInt128 add(CompUInt128 other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public CompUInt128 multiply(CompUInt128 other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public CompUInt128 subtract(CompUInt128 other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public CompUInt128 negateUInt() {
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

    @Override
    public UInt64 getLeastSignificant() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public UInt64 getMostSignificant() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public UInt64 getLeastSignificantAsHigh() {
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
    public CompUInt128 shiftLowIntoHigh() {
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
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public byte[] toByteArray() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static BigInteger extractValue(FieldElement element) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void toByteArrayLong(byte[] bytes, int start, long value) {
        int offset = bytes.length - start - 1;
        for (int i = 0; i < 8; i++) {
            bytes[offset - i] = (byte) (value & 0xFF);
            value >>>= 8;
        }
    }

    private void toByteArray(byte[] bytes, int start, int value) {
        int offset = bytes.length - start - 1;
        for (int i = 0; i < 4; i++) {
            bytes[offset - i] = (byte) (value & 0xFF);
            value >>>= 8;
        }
    }

    private static long toLong(byte[] bytes, int start) {
        int flipped = bytes.length - start - 1;
        return (bytes[flipped] & 0xFFL) | (bytes[flipped - 1] & 0xFFL) << 8 | (bytes[flipped - 2] & 0xFFL) << 16 | (bytes[flipped - 3] & 0xFFL) << 24 | (bytes[flipped - 4] & 0xFFL) << 32 | (bytes[flipped - 5] & 0xFFL) << 40 | (bytes[flipped - 6] & 0xFFL) << 48 | (bytes[flipped - 7] & 0xFFL) << 56;
    }

    private static int toInt(byte[] bytes, int start) {
        int flipped = bytes.length - start - 1;
        return (bytes[flipped] & 0xFF) | (bytes[flipped - 1] & 0xFF) << 8 | (bytes[flipped - 2] & 0xFF) << 16 | (bytes[flipped - 3] & 0xFF) << 24;
    }
}
